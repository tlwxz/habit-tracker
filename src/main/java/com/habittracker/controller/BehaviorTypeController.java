package com.habittracker.controller;

import com.habittracker.entity.BehaviorType;
import com.habittracker.service.BehaviorTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/behavior-types")
public class BehaviorTypeController {

    @Autowired
    private BehaviorTypeService behaviorTypeService;

    // 列表页
    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("types", behaviorTypeService.list());
        return "admin/behavior-types";
    }

    // 删除
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, Model model) {
        if (!behaviorTypeService.canDeleteType(id)) {
            model.addAttribute("error", "该行为类型已被使用，无法删除");
            return "admin/behavior-types";
        }
        behaviorTypeService.deleteType(id);
        return "redirect:/admin/behavior-types/list";
    }

    // 新增页面
    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("type", new BehaviorType());
        return "admin/behavior-type-add";
    }

    // 保存新增：改为 /save 免冲突
    @PostMapping("/save")
    public String saveAdd(@ModelAttribute BehaviorType type) {
        behaviorTypeService.addType(type);
        return "redirect:/admin/behavior-types/list";
    }

    // 编辑页面
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        model.addAttribute("type", behaviorTypeService.findById(id));
        return "admin/behavior-type-edit";
    }

    // 更新
    @PostMapping("/update")
    public String update(@ModelAttribute BehaviorType type) {
        behaviorTypeService.updateType(type);
        return "redirect:/admin/behavior-types/list";
    }
}
