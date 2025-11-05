package com.prescription.controller;

import com.prescription.entity.Prescription;
import com.prescription.services.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService service;

    // List prescriptions (with optional date filter)
    @GetMapping
    public String listPrescriptions(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            Model model) {

        if (startDate == null) startDate = LocalDate.now().withDayOfMonth(1);
        if (endDate == null) endDate = LocalDate.now();

        List<Prescription> prescriptions = service.getByDateRange(startDate, endDate);
        model.addAttribute("prescriptions", prescriptions);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);

        return "prescriptions";
    }

    // Show create form
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "create_prescription";
    }

    // Save new prescription
    @PostMapping("/create")
    public String createPrescription(@ModelAttribute Prescription prescription) {
        service.save(prescription);
        return "redirect:/prescriptions";
    }

    // Show edit form
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("prescription", service.getById(id));
        return "edit_prescription";
    }

    // Update prescription
    @PostMapping("/edit")
    public String updatePrescription(@ModelAttribute Prescription prescription) {
        service.update(prescription);
        return "redirect:/prescriptions";
    }

    // Delete prescription
    @GetMapping("/delete/{id}")
    public String deletePrescription(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/prescriptions";
    }
}
