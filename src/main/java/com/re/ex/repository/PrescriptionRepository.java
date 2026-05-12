package com.re.ex.repository;

import com.re.ex.model.entity.Prescription;

import java.util.List;

public interface PrescriptionRepository {
    List<Prescription> findAll();
    Prescription findById(Long id);
    void save(Prescription prescription);
    List<Prescription> findByPatientCode(String patientCode);
}

