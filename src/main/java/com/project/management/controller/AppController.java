package com.project.management.controller;

import com.project.management.entity.Student;
import com.project.management.service.SchoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AppController {

    @Autowired
    private SchoolService service;

    @GetMapping("/")
    public String home() {
        return "redirect:/list";
    }

    @GetMapping("/list")
    public String showList(Model model) {
        model.addAttribute("allStudents", service.getAll());
        return "list-students";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }

    @GetMapping("/save")
    public String redirectSave() {
        return "redirect:/add";
    }

    @PostMapping("/save")
    public String saveData(@ModelAttribute("student") Student s) {
        try {
            service.saveStudent(s);
            return "redirect:/list";
        } catch (Exception e) {
            return "add-student";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student existing = service.getById(id);
        model.addAttribute("student", existing);
        return "update-student";
    }
}