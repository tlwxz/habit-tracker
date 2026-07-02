package com.habittracker.service;

import com.habittracker.entity.Achievement;
import com.habittracker.entity.UserAchievement;
import com.habittracker.mapper.AchievementMapper;
import com.habittracker.mapper.BehaviorRecordMapper;
import com.habittracker.mapper.UserAchievementMapper;

import org.mybatis.logging.Logger;
import org.mybatis.logging.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AchievementService {

    @Autowired
    private AchievementMapper achievementMapper;

    @Autowired
    private UserAchievementMapper userAchievementMapper;

    @Autowired
    private BehaviorRecordMapper recordMapper;

    private static final Logger log = LoggerFactory.getLogger(AchievementService.class);

    /*================== 查询 / 新增 ==================*/

    public List<Achievement> getAllAchievements() {
        return achievementMapper.findAll();
    }

    public void addAchievement(Achievement achievement) {
        achievementMapper.insert(achievement);
    }

    public long getAchievementCount() {
        return achievementMapper.countAll();
    }

    public int getEarnedCount(Long userId) {
        return achievementMapper.countEarnedAchievements(userId);
    }

    public List<UserAchievement> getUserAchievements(Long userId) {
        return userAchievementMapper.findByUserId(userId);
    }

    /*================== 用户成就列表（带 earned 标记） ==================*/

    public List<Achievement> findUserAchievements(Long userId) {
        List<Achievement> allAchievements = achievementMapper.findAll();
        List<UserAchievement> userAchievements = userAchievementMapper.findByUserId(userId);

        for (Achievement ach : allAchievements) {
            ach.setEarned(userAchievements.stream()
                    .anyMatch(e -> e.getAchievementId().equals(ach.getId())));
        }
        return allAchievements;
    }

    /*================== 自动发奖（打卡后触发） ==================*/

    @Transactional
    public void checkAndAwardAchievements(Long userId, Long behaviorTypeId) {
        List<Achievement> list = achievementMapper.findAll();
        for (Achievement a : list) {
            if (alreadyHave(userId, a.getId())) continue;
            if (meetCondition(userId, behaviorTypeId, a)) {
                UserAchievement ua = new UserAchievement();
                ua.setUserId(userId);
                ua.setAchievementId(a.getId());
                try {
                    userAchievementMapper.insert(ua);
                } catch (Exception e) {
                    System.err.println("插入成就失败: " + e.getMessage());
                }
            }
        }
    }

    /*================== 手动领取 ==================*/

    @Transactional
    public void claimAchievement(Long userId, Long achievementId) {
        // 1. 重复领取校验
        if (alreadyHave(userId, achievementId)) {
            throw new RuntimeException("已拥有该成就");
        }

        // 2. 是否满足条件
        if (!meetCondition(userId, achievementId)) {
            throw new RuntimeException("不满足领取条件");
        }

        // 3. 发奖
        UserAchievement ua = new UserAchievement();
        ua.setUserId(userId);
        ua.setAchievementId(achievementId);
        userAchievementMapper.insert(ua);
    }

    /*================== 私有辅助方法 ==================*/

    private boolean alreadyHave(Long userId, Long achievementId) {
        return userAchievementMapper.exists(userId, achievementId);
    }

    /**
     * 供手动领取调用的重载：只传 achievementId，behaviorTypeId 用 null 做全量检查
     */
    public boolean meetCondition(Long userId, Long achievementId) {
        Achievement achievement = achievementMapper.findById(achievementId);
        if (achievement == null) return false;
        return meetCondition(userId, null, achievement);
    }

    /**
     * 核心条件判断逻辑
     */
    private boolean meetCondition(Long userId, Long behaviorTypeId, Achievement a) {
        String type = a.getRequirementType();
        int val = a.getRequirementValue();

        switch (type) {
            case "COUNT":
                if (behaviorTypeId == null || behaviorTypeId.equals(a.getBehaviorTypeId())) {
                    return recordMapper.countByUserAndType(userId, a.getBehaviorTypeId()) >= val;
                }
                break;
            case "QUANTITY":
                if (behaviorTypeId == null || behaviorTypeId.equals(a.getBehaviorTypeId())) {
                    BigDecimal sum = recordMapper.sumQuantityByUserAndType(userId, a.getBehaviorTypeId());
                    return sum != null && sum.compareTo(new BigDecimal(val)) >= 0;
                }
                break;
            default:
                return false;
        }
        return false;
    }
    /**
     * 更新成就（含图标上传）
     */
    @Transactional
    public void update(Achievement achievement, MultipartFile iconFile) {
        // 1. 如果有新图标，先保存文件
        if (iconFile != null && !iconFile.isEmpty()) {
            try {
                String fileName = System.currentTimeMillis() + "_" + iconFile.getOriginalFilename();
                java.io.File dir = new java.io.File("images/avatars/");
                if (!dir.exists()) dir.mkdirs();
                iconFile.transferTo(new java.io.File(dir, fileName));
                // ② 字段叫 icon，不是 iconUrl
                achievement.setIcon("/images/avatars/" + fileName);
            } catch (Exception e) {
                throw new RuntimeException("图标保存失败: " + e.getMessage());
            }
        }
        // ② 方法叫 update，不是 updateById
        achievementMapper.update(achievement);
    }
    public Achievement findById(Long id) {
        return achievementMapper.findById(id);
    }
}