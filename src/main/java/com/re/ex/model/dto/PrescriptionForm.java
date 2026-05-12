package com.re.ex.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PrescriptionForm {

    @NotBlank(message = "Patient code is required")
    private String patientCode;

    @NotBlank(message = "Patient name is required")
    private String patientName;

    @NotNull(message = "Medicine selection is required")
    private Long medicineId;

    @Min(value = 0, message = "Quantity must be non-negative")
    private int quantity;

    public String getPatientCode() {
        return patientCode;
    }

    public void setPatientCode(String patientCode) {
        this.patientCode = patientCode;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public Long getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(Long medicineId) {
        this.medicineId = medicineId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

