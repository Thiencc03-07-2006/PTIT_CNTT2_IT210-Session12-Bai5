package com.example.bai5.controller;

import com.example.bai5.model.Doctor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    private List<Doctor> doctors = new ArrayList<>();

    @Value("${hospital.name}")
    private String hospitalName;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("doctors", doctors);
        model.addAttribute("hospitalName", hospitalName);
        return "list";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Doctor doctor) {
        doctors.add(doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable String id, Model model) {
        Doctor d = doctors.stream()
                .filter(doc -> doc.getId().equals(id))
                .findFirst()
                .orElse(null);

        model.addAttribute("doctor", d);
        return "form";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Doctor doctor) {
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getId().equals(doctor.getId())) {
                doctors.set(i, doctor);
            }
        }
        return "redirect:/doctors";
    }

    @GetMapping("/search")
    public String search(@RequestParam(required = false) String phone, Model model) {
        List<Doctor> result;

        if (phone == null || phone.isEmpty()) {
            result = doctors;
        } else {
            result = doctors.stream()
                    .filter(d -> d.getPhone() != null && d.getPhone().contains(phone))
                    .toList();
        }

        model.addAttribute("doctors", result);
        model.addAttribute("hospitalName", hospitalName);
        model.addAttribute("keyword", phone);
        return "list";
    }
}