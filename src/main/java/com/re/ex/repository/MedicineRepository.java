package com.re.ex.repository;

import com.re.ex.model.entity.Medicine;

import java.util.List;

public interface MedicineRepository {
    public List<Medicine> findByName(String name);
    public List<Medicine> findAll();
    public Medicine findById(Long id);
}
