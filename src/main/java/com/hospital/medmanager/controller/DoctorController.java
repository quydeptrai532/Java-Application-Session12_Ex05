package com.hospital.medmanager.controller;

import com.hospital.medmanager.model.Doctor;
import com.hospital.medmanager.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorRepository repository;

    @Value("${hospital.name}")
    private String hospitalName;

    public DoctorController(DoctorRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public String listDoctors(@RequestParam(value = "phone", required = false) String phone, Model model) {
        List<Doctor> doctors;

        if (phone != null && !phone.trim().isEmpty()) {
            doctors = repository.findByPhone(phone);
        } else {
            doctors = repository.findAll();
        }

        model.addAttribute("hospitalName", hospitalName);
        model.addAttribute("doctors", doctors);
        model.addAttribute("searchPhone", phone); // Giữ lại từ khóa trên ô tìm kiếm
        return "list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        model.addAttribute("pageTitle", "Thêm mới Bác sĩ");
        return "form"; // Sẽ trả về file form.html
    }

    @PostMapping("/add")
    public String processAddDoctor(@ModelAttribute("doctor") Doctor doctor) {
        if (doctor.getAvatar() == null || doctor.getAvatar().trim().isEmpty()) {
            doctor.setAvatar("default-avatar.png");
        }

        repository.save(doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        Optional<Doctor> existingDoctor = repository.findById(id);

        if (existingDoctor.isPresent()) {
            model.addAttribute("doctor", existingDoctor.get());
            model.addAttribute("pageTitle", "Cập nhật thông tin Bác sĩ");
            return "form";
        } else {
            return "redirect:/doctors";
        }
    }

    @PostMapping("/edit")
    public String processEditDoctor(@ModelAttribute("doctor") Doctor doctor) {
        if (doctor.getAvatar() == null || doctor.getAvatar().trim().isEmpty()) {
            doctor.setAvatar("default-avatar.png");
        }

        repository.update(doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/delete/{id}")
    public String deleteDoctor(@PathVariable("id") String id) {
        repository.delete(id);
        return "redirect:/doctors";
    }
}