package com.prescription.repo;

import com.prescription.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface PrescriptionRepository extends JpaRepository<Prescription,Long> {
    @Query("SELECT p.prescriptionDate, COUNT(p) FROM Prescription p GROUP BY p.prescriptionDate")
    List<Object[]> getDayWisePrescriptionCount();
    List<Prescription> findByPrescriptionDateBetween(LocalDate start, LocalDate end);

}
