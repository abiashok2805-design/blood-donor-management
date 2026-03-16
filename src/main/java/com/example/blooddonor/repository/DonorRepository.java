package com.example.blooddonor.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.blooddonor.model.Donor;

public interface DonorRepository extends JpaRepository<Donor, Long>{

    @Query("SELECT d FROM Donor d WHERE " +
            "LOWER(d.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(d.city) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(d.bloodGroup) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(d.gender) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(d.phone) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Donor> searchDonors(String keyword);

    @Query("SELECT d.bloodGroup, COUNT(d) FROM Donor d GROUP BY d.bloodGroup")
    List<Object[]> countByBloodGroup();

    @Query("SELECT COALESCE(MAX(d.id),0) FROM Donor d")
    Long getMaxId();
}