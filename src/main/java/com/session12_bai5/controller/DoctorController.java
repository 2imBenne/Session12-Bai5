package com.session12_bai5.controller;

import com.session12_bai5.model.Doctor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hospitalHotline;

    private static List<Doctor> doctors = new ArrayList<>();

    static {
        doctors.add(new Doctor("BS01", "Nguyễn Văn A", "Tim Mạch", 10, "0901234567", "Hà Nội", LocalDate.of(2015, 5, 10), "doctor1.png"));
        doctors.add(new Doctor("BS02", "Trần Thị B", "Nhi Khoa", 5, "0987654321", "TP. HCM", LocalDate.of(2020, 8, 15), "doctor2.png"));
    }

    @GetMapping
    public String listDoctors(Model model, @RequestParam(value = "phone", required = false) String phone) {
        List<Doctor> result = doctors;
        if (phone != null && !phone.isEmpty()) {
            result = doctors.stream()
                    .filter(d -> d.getPhone().contains(phone))
                    .collect(Collectors.toList());
        }
        model.addAttribute("doctors", result);
        model.addAttribute("hospitalName", hospitalName);
        model.addAttribute("hospitalHotline", hospitalHotline);
        model.addAttribute("searchPhone", phone);
        return "doctor-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        model.addAttribute("hospitalName", hospitalName);
        return "doctor-form";
    }

    @PostMapping("/add")
    public String addDoctor(@ModelAttribute Doctor doctor) {
        doctors.add(doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, Model model) {
        Doctor doctor = doctors.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);
        if (doctor == null) {
            return "redirect:/doctors";
        }
        model.addAttribute("doctor", doctor);
        model.addAttribute("hospitalName", hospitalName);
        return "doctor-form";
    }

    @PostMapping("/edit")
    public String editDoctor(@ModelAttribute Doctor updatedDoctor) {
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getId().equals(updatedDoctor.getId())) {
                doctors.set(i, updatedDoctor);
                break;
            }
        }
        return "redirect:/doctors";
    }
}
