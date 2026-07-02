// AdminController.java
package com.habittracker.controller;

import com.habittracker.entity.*;
import com.habittracker.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private BehaviorTypeService behaviorTypeService;

    @Autowired
    private AchievementService achievementService;

    @Autowired
    private UserService userService;

    @Autowired
    private OperationLogService operationLogService;

    @Autowired
    private BehaviorRecordService behaviorRecordService;

    /* ================== 登录/退出 ================== */

    @GetMapping("/login")
    public String showLoginForm() {
        return "admin/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {
        Admin admin = adminService.login(username, password);
        if (admin != null) {
            session.setAttribute("loginAdmin", admin);
            operationLogService.logOperation(admin.getId(), "LOGIN", "管理员登录", getClientIp());
            return "redirect:/admin/dashboard";
        } else {
            redirectAttributes.addFlashAttribute("error", "用户名或密码错误");
            return "redirect:/admin/login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        Admin admin = (Admin) session.getAttribute("loginAdmin");
        if (admin != null) {
            operationLogService.logOperation(admin.getId(), "LOGOUT", "管理员退出", getClientIp());
        }
        session.invalidate();
        return "redirect:/admin/login";
    }

    /* ================== 首页 ================== */

    @GetMapping("")
    public String index() {
        return "redirect:/admin/dashboard";
    }

    @PostMapping("")
    public String indexPost() {
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        if (session.getAttribute("loginAdmin") == null) {
            return "redirect:/admin/login";
        }
        model.addAttribute("userCount", userService.getUserCount());
        model.addAttribute("recordCount", behaviorRecordService.getTotalRecordCount());
        model.addAttribute("achievementCount", achievementService.getAchievementCount());
        model.addAttribute("todayActiveUsers", userService.getTodayActiveUsers());
        return "admin/dashboard";
    }

    /* ================== 行为类型 ================== */

    @GetMapping("/behavior-types")
    public String manageBehaviorTypes(Model model, HttpSession session) {
        if (session.getAttribute("loginAdmin") == null) {
            return "redirect:/admin/login";
        }
        model.addAttribute("types", behaviorTypeService.getAllTypes());
        return "admin/behavior-types";
    }

    @PostMapping("/behavior-types/add")
    public String addBehaviorType(@ModelAttribute BehaviorType type,
                                  @RequestParam("iconFile") MultipartFile iconFile,
                                  HttpSession session,
                                  RedirectAttributes redirectAttributes) {
        try {
            Admin admin = (Admin) session.getAttribute("loginAdmin");
            if (admin == null) return "redirect:/admin/login";

            if (!iconFile.isEmpty()) {
                String filename = System.currentTimeMillis() + "_" + iconFile.getOriginalFilename();
                Path path = Paths.get("src/main/resources/static/images/icons/" + filename);
                Files.createDirectories(path.getParent());
                Files.write(path, iconFile.getBytes());
                type.setIcon("/images/icons/" + filename);
            }
            behaviorTypeService.addType(type);
            operationLogService.logOperation(admin.getId(), "ADD_BEHAVIOR_TYPE",
                    "添加行为类型：" + type.getName(), getClientIp());
            redirectAttributes.addFlashAttribute("success", "行为类型添加成功！");
            return "redirect:/admin/behavior-types";
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("error", "图标上传失败");
            return "redirect:/admin/behavior-types";
        }
    }

    /* ================== 成就管理 ================== */

    @GetMapping("/achievements")
    public String manageAchievements(Model model, HttpSession session) {
        if (session.getAttribute("loginAdmin") == null) {
            return "redirect:/admin/login";
        }
        model.addAttribute("achievements", achievementService.getAllAchievements());
        model.addAttribute("behaviorTypes", behaviorTypeService.list());
        return "admin/achievements";
    }

    /**
     * 解决 POST /admin/achievements 405 问题
     */
    @PostMapping("/achievements")
    public String achievementsPost() {
        return "redirect:/admin/achievements";
    }

    @PostMapping("/achievements/add")
    public String addAchievement(@ModelAttribute Achievement achievement,
                                 @RequestParam("iconFile") MultipartFile iconFile,
                                 @RequestParam(value = "behaviorTypeId", required = false) Long behaviorTypeId,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        try {
            Admin admin = (Admin) session.getAttribute("loginAdmin");
            if (admin == null) return "redirect:/admin/login";

            if (behaviorTypeId != null) {
                achievement.setBehaviorTypeId(behaviorTypeId);
            }
            if (!iconFile.isEmpty()) {
                String filename = System.currentTimeMillis() + "_" + iconFile.getOriginalFilename();
                Path path = Paths.get("src/main/resources/static/images/achievements/" + filename);
                Files.createDirectories(path.getParent());
                Files.write(path, iconFile.getBytes());
                achievement.setIcon("/images/achievements/" + filename);
            }
            achievementService.addAchievement(achievement);
            operationLogService.logOperation(admin.getId(), "ADD_ACHIEVEMENT",
                    "添加成就：" + achievement.getName(), getClientIp());
            redirectAttributes.addFlashAttribute("success", "成就添加成功！");
            return "redirect:/admin/achievements";
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("error", "图标上传失败");
            return "redirect:/admin/achievements";
        }
    }

    /* ====== 缺失接口：编辑 + 更新 ====== */
    @GetMapping("/achievements/edit/{id}")
    @ResponseBody
    public Achievement edit(@PathVariable Long id) {
        return achievementService.findById(id);   // 返回 JSON 给 loadAchievement 用
    }

    @PostMapping("/achievements/update")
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

    /* ================== 日志 & 活跃度 ================== */

    @GetMapping("/operation-logs")
    public String operationLogs(Model model, HttpSession session) {
        if (session.getAttribute("loginAdmin") == null) {
            return "redirect:/admin/login";
        }
        model.addAttribute("logs", operationLogService.getRecentLogs(100));
        return "admin/operation-logs";
    }

    @GetMapping("/user-activity")
    public String userActivity(Model model, HttpSession session) {
        if (session.getAttribute("loginAdmin") == null) {
            return "redirect:/admin/login";
        }
        model.addAttribute("activeUsers", userService.getActiveUsers(20));
        model.addAttribute("activityStats", userService.getActivityStatistics());
        return "admin/user-activity";
    }

    private String getClientIp() {
        return "127.0.0.1"; // 简化实现
    }
}