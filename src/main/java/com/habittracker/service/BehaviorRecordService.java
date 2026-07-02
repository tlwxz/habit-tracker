package com.habittracker.service;

import com.habittracker.entity.BehaviorRecord;
import com.habittracker.entity.WeeklyStat;
import com.habittracker.mapper.BehaviorRecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.TextStyle;
import java.util.*;

@Service
public class BehaviorRecordService {

    @Autowired
    private BehaviorRecordMapper recordMapper;

    @Autowired
    private AchievementService achievementService;

    @Transactional
    public void addRecord(BehaviorRecord record) {
        record.setRecordDate(LocalDate.now());
        recordMapper.insert(record);
        achievementService.checkAndAwardAchievements(record.getUserId(), record.getBehaviorTypeId());
    }

    public List<BehaviorRecord> getUserRecords(Long userId) {
        return recordMapper.findByUserId(userId);
    }

    public int getWeeklyCount(Long userId, Long behaviorTypeId) {
        return recordMapper.countByUserAndTypeAfterDate(userId, behaviorTypeId, LocalDate.now().minusWeeks(1));
    }

    public int getMonthlyCount(Long userId, Long behaviorTypeId) {
        return recordMapper.countByUserAndTypeAfterDate(userId, behaviorTypeId, LocalDate.now().minusMonths(1));
    }

    public Long getTotalRecordCount() {
        return recordMapper.countAll();
    }

    public void save(BehaviorRecord record) {
        recordMapper.insert(record);
    }

    public List<BehaviorRecord> listByUser(Long userId) {
        return recordMapper.findByUserId(userId);
    }

    /* 每周统计：兜底空值，杜绝 NPE */
    public WeeklyStat weeklyStat(Long userId) {
        Map<String, Object> raw = recordMapper.weeklyStat(userId);
        if (raw == null || raw.isEmpty()) {
            return new WeeklyStat(Collections.emptyList(), Collections.emptyList());
        }

        Object dateObj = raw.get("date");
        if (dateObj == null) {
            return new WeeklyStat(Collections.emptyList(), Collections.emptyList());
        }
        Long epoch = ((Number) dateObj).longValue();
        LocalDate ld = Instant.ofEpochMilli(epoch)
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
        int cnt = ((Number) raw.get("count")).intValue();

        return new WeeklyStat(
                Collections.singletonList(ld.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.CHINA)),
                Collections.singletonList(cnt));
    }
}