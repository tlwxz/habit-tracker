package com.habittracker.controller;

import com.habittracker.service.CaptchaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.UUID;

// 创建 CaptchaController.java
@Controller
public class CaptchaController {

    @Autowired
    private CaptchaService captchaService;

    @GetMapping("/captcha")
    public void getCaptcha(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 设置响应头
        response.setHeader("Cache-Control", "no-cache");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);
        response.setContentType("image/jpeg");

        // 生成验证码
        String captchaId = UUID.randomUUID().toString();
        String captchaText = captchaService.generateCaptcha();

        // 将验证码存储到session中
        HttpSession session = request.getSession();
        session.setAttribute("captchaId", captchaId);
        session.setAttribute("captchaText", captchaText);

        // 生成验证码图片
        BufferedImage image = captchaService.createCaptchaImage(captchaText);

        // 输出图片
        ImageIO.write(image, "jpg", response.getOutputStream());
    }
}
