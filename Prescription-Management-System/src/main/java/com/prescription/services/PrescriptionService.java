package com.prescription.services;
import com.prescription.entity.Prescription;

import java.time.LocalDate;
import java.util.List;
public interface PrescriptionService {
    Prescription save(Prescription prescription);
    Prescription update(Prescription prescription);
    void delete(Long id);
    Prescription getById(Long id);
    List<Prescription> getByDateRange(LocalDate start, LocalDate end);
    List<Prescription> getAll();
}
