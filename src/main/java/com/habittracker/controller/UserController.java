package com.habittracker.controller;

import com.habittracker.entity.User;
import com.habittracker.service.CaptchaService;
import com.habittracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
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

@Controller
@RequestMapping("/user")
public class UserController {

    static {
        System.out.println(">>> UserController loaded");
    }

    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    // 添加验证码服务依赖注入
    @Autowired
    private CaptchaService captchaService;

    /* ---------- 登录 ---------- */
    @GetMapping("/login")
    public String loginPage() {
        return "/user/loginPage";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        @RequestParam String captcha,
                        HttpSession session,
                        RedirectAttributes ra) {

        // 1. 验证验证码
        String sessionCaptcha = (String) session.getAttribute("captchaText");
        if (sessionCaptcha == null || !captchaService.isCaptchaValid(captcha, sessionCaptcha)) {
            ra.addFlashAttribute("error", "验证码错误");
            return "redirect:/user/login";
        }

        // 2. 清除验证码，防止重复使用
        session.removeAttribute("captchaText");

        // 3. 验证用户名和密码
        User u = userService.login(username, password);
        if (u == null) {
            ra.addFlashAttribute("error", "账号或密码错误");
            return "redirect:/user/login";
        }

        // 4. 登录成功
        session.setAttribute("loginUser", u);
        return "redirect:/user/dashboard";
    }

    /* ---------- 注册 ---------- */
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "user/register";
    }

    @PostMapping("/register")
    public String register(User user, RedirectAttributes ra) {
        userService.register(user);
        ra.addFlashAttribute("success", "注册成功，请登录");
        return "redirect:/user/login";
    }

    /* ---------- 退出 ---------- */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    /* ---------- 仪表盘 ---------- */
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return "redirect:/user/login";
        }
        model.addAttribute("weeklyCount", userService.weeklyCount(user.getId()));
        model.addAttribute("monthlyCount", userService.monthlyCount(user.getId()));
        model.addAttribute("achievementCount", userService.achievementCount(user.getId()));
        model.addAttribute("recentRecords", userService.recentRecords(user.getId(), 5));

        /* ✅ 直接把 List 丢给模板 */
        model.addAttribute("activityList", userService.getActivityStatistics());
        return "user/dashboard";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return "redirect:/user/login";
        }
        model.addAttribute("user", user);
        return "user/profile";
    }

    @PostMapping("/profile/info")
    public String updateProfileInfo(@ModelAttribute User user, HttpSession session, RedirectAttributes ra) {
        User currentUser = (User) session.getAttribute("loginUser");
        if (currentUser == null) {
            return "redirect:/user/login";
        }

        userService.updateUserInfo(currentUser.getId(), user.getName(), user.getEmail(), user.getPhone());

        session.setAttribute("loginUser", userService.findById(currentUser.getId()));

        ra.addFlashAttribute("success", "个人信息更新成功！");
        return "redirect:/user/profile";
    }

    /* ---------- 头像上传 ---------- */
    @PostMapping("/uploadAvatar")
    @ResponseBody
    public String uploadAvatar(@RequestParam("file") MultipartFile file,
                               HttpSession session) {
        if (file.isEmpty()) return "error|文件为空";
        try {
            String name = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path path = Paths.get("src/main/resources/static/images/avatars/" + name);
            Files.createDirectories(path.getParent());
            Files.write(path, file.getBytes());

            User user = (User) session.getAttribute("loginUser");
            String avatarPath = "/images/avatars/" + name;
            userService.updateAvatar(user.getId(), avatarPath);

            user.setAvatar(avatarPath);
            session.setAttribute("loginUser", user);

            return "success|" + name;
        } catch (IOException e) {
            return "error|上传失败";
        }
    }

    /* ---------- 修改密码 ---------- */
    @PostMapping("/profile/password")
    public String updatePassword(@RequestParam String oldPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 HttpSession session,
                                 RedirectAttributes ra) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            return "redirect:/user/login";
        }

        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            ra.addFlashAttribute("error", "原密码错误");
            return "redirect:/user/profile#password";
        }

        if (!newPassword.equals(confirmPassword)) {
            ra.addFlashAttribute("error", "两次新密码输入不一致");
            return "redirect:/user/profile#password";
        }

        if (newPassword.length() < 6) {
            ra.addFlashAttribute("error", "新密码至少6位");
            return "redirect:/user/profile#password";
        }

        String encodedPassword = passwordEncoder.encode(newPassword);
        userService.updatePassword(user.getId(), encodedPassword);

        user.setPassword(encodedPassword);
        session.setAttribute("loginUser", user);

        ra.addFlashAttribute("success", "密码修改成功！");
        return "redirect:/user/profile";
    }
}
