package com.habittracker.controller;

import com.habittracker.entity.BehaviorRecord;
import com.habittracker.entity.User;
import com.habittracker.service.BehaviorRecordService;
import com.habittracker.service.BehaviorTypeService;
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
import java.time.LocalDate;

@Controller
@RequestMapping("/record")
public class BehaviorRecordController {

    @Autowired private BehaviorRecordService recordService;
    @Autowired private BehaviorTypeService typeService;

    /* 新增记录页面 */
    @GetMapping("/add")
    public String addPage(Model model, HttpSession session){
        if(session.getAttribute("loginUser")==null) return "redirect:/user/login";
        model.addAttribute("types", typeService.list());
        model.addAttribute("record", new BehaviorRecord());
        return "record/add";
    }

    /* 提交记录 */
    @PostMapping("/add")
    public String add(@ModelAttribute BehaviorRecord record,
                      @RequestParam("imageFile") MultipartFile imageFile,
                      HttpSession session,
                      RedirectAttributes ra){
        User user = (User) session.getAttribute("loginUser");
        record.setUserId(user.getId());
        record.setRecordDate(LocalDate.now());

        if(!imageFile.isEmpty()){
            try{
                String name = System.currentTimeMillis()+"_"+imageFile.getOriginalFilename();
                Path path = Paths.get("src/main/resources/static/images/proofs/"+name);
                Files.createDirectories(path.getParent());
                Files.write(path, imageFile.getBytes());
                record.setImageProof("/images/proofs/"+name);
            }catch (IOException e){
                ra.addFlashAttribute("error","图片上传失败");
                return "redirect:/record/add";
            }
        }
        recordService.save(record);
        ra.addFlashAttribute("success","打卡成功！");
        return "redirect:/record/list";
    }

    /* 列表 */
    @GetMapping("/list")
    public String list(HttpSession session, Model model){
        User user = (User) session.getAttribute("loginUser");
        if(user==null) return "redirect:/user/login";
        model.addAttribute("records", recordService.listByUser(user.getId()));
        return "record/list";
    }

    /* 统计 —— 不再依赖请求参数 epoch，直接走 Service 兜底逻辑 */
    @GetMapping("/statistics")
    public String statistics(HttpSession session, Model model){
        User user = (User) session.getAttribute("loginUser");
        if(user==null) return "redirect:/user/login";
        model.addAttribute("weeklyStats", recordService.weeklyStat(user.getId()));
        return "record/statistics";
    }
}