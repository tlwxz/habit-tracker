package com.habittracker.controller;

import com.habittracker.entity.Achievement;
import com.habittracker.entity.User;
import com.habittracker.service.AchievementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/achievement")
public class AchievementController {

    @Autowired
    @Lazy
    private AchievementService achievementService;

    @PostMapping("/update")
    @ResponseBody
    public Map<String, Object> update(@ModelAttribute Achievement achievement,
                                      @RequestParam("iconFile") MultipartFile iconFile) {
        Map<String, Object> result = new HashMap<>();

        try {
            achievementService.update(achievement, iconFile);
            result.put("success", true);
            result.put("message", "更新成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "更新失败：" + e.getMessage());
        }

        return result;
    }


    /* 成就墙 */
    @GetMapping("/wall")
    public String wall(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return "redirect:/user/login";
        }

        // 获取用户所有成就（含未获得），并标记是否已获得
        List<Achievement> achievements = achievementService.findUserAchievements(user.getId());
        int earnedCount = achievementService.getEarnedCount(user.getId());
        long totalCount = achievementService.getAchievementCount();

        model.addAttribute("achievements", achievements);
        model.addAttribute("earnedCount", earnedCount);
        model.addAttribute("totalCount", totalCount);

        return "achievement/wall";
    }

    /**
     * 领取成就
     */
    @PostMapping("/claim/{achievementId}")
    @ResponseBody
    public Map<String, Object> claimAchievement(@PathVariable Long achievementId, HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("loginUser");
            if (user == null) {
                result.put("success", false);
                result.put("message", "请先登录");
                return result;
            }

            // 检查是否满足领取条件
            if (!achievementService.meetCondition(user.getId(), achievementId)) {
                result.put("success", false);
                result.put("message", "不满足领取条件");
                return result;
            }

            // 领取成就
            achievementService.claimAchievement(user.getId(), achievementId);
            result.put("success", true);
            result.put("message", "领取成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "领取失败：" + e.getMessage());
        }

        return result;
    }
}
