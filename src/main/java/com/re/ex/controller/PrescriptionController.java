package com.re.ex.controller;

import com.re.ex.model.dto.PrescriptionForm;
import com.re.ex.model.entity.Medicine;
import com.re.ex.model.entity.Prescription;
import com.re.ex.model.entity.PrescriptionDetail;
import com.re.ex.repository.MedicineRepository;
import com.re.ex.repository.PrescriptionRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    private final PrescriptionRepository prescriptionRepository;
    private final MedicineRepository medicineRepository;

    public PrescriptionController(PrescriptionRepository prescriptionRepository, MedicineRepository medicineRepository) {
        this.prescriptionRepository = prescriptionRepository;
        this.medicineRepository = medicineRepository;
    }

    @GetMapping
    public String list(Model model) {
        List<Prescription> prescriptions = prescriptionRepository.findAll();
        model.addAttribute("prescriptions", prescriptions);
        return "prescriptions/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("prescriptionForm", new PrescriptionForm());
        model.addAttribute("medicines", medicineRepository.findAll());
        return "prescriptions/form";
    }

    @PostMapping("/new")
    public String createSubmit(@Valid @ModelAttribute("prescriptionForm") PrescriptionForm form, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("medicines", medicineRepository.findAll());
            return "prescriptions/form";
        }

        Medicine medicine = medicineRepository.findById(form.getMedicineId());
        if (medicine == null) {
            bindingResult.rejectValue("medicineId", "NotFound", "Selected medicine not found");
            model.addAttribute("medicines", medicineRepository.findAll());
            return "prescriptions/form";
        }

        if (form.getQuantity() < 0) {
            bindingResult.rejectValue("quantity", "Negative", "Quantity cannot be negative");
            model.addAttribute("medicines", medicineRepository.findAll());
            return "prescriptions/form";
        }

        Prescription p = new Prescription();
        p.setPatientCode(form.getPatientCode());
        p.setPatientName(form.getPatientName());
        PrescriptionDetail detail = new PrescriptionDetail();
        detail.setMedicine(medicine);
        detail.setQuantity(form.getQuantity());
        p.getDetails().add(detail);

        prescriptionRepository.save(p);

        return "redirect:/prescriptions";
    }

    @GetMapping("/search")
    public String search(@RequestParam(name = "q", required = false) String q, Model model) {
        List<Prescription> result = null;
        if (q == null || q.isBlank()) {
            result = prescriptionRepository.findAll();
        } else {
            result = prescriptionRepository.findByPatientCode(q);
        }
        model.addAttribute("prescriptions", result);
        model.addAttribute("q", q);
        return "prescriptions/list";
    }
}

