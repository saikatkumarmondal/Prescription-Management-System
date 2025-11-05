package com.prescription.services.impl;

import com.prescription.entity.Prescription;
import com.prescription.repo.PrescriptionRepository;
import com.prescription.services.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service  // <- Important! Makes Spring detect this as a bean
public class PrescriptionServiceImpl implements PrescriptionService {
    @Autowired
    private PrescriptionRepository repo;

    @Override
    public Prescription save(Prescription prescription) {
        return repo.save(prescription);
    }

    @Override
    public Prescription update(Prescription prescription) {
        return repo.save(prescription);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public Prescription getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Prescription not found"));
    }

    @Override
    public List<Prescription> getByDateRange(LocalDate start, LocalDate end) {
        return repo.findByPrescriptionDateBetween(start, end);
    }

    @Override
    public List<Prescription> getAll() {
        return repo.findAll();
    }
}
