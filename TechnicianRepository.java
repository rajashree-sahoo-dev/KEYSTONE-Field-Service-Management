package com.key_stone.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.key_stone.Entity.Technician;
import com.key_stone.Enum.AvailableStatus;

@Repository
public interface TechnicianRepository extends JpaRepository<Technician, Long> {

    Optional<Technician> findByEmpCode(String empCode);
    Optional<Technician> findByEmail(String email);
    List<Technician> findByActiveTrue();
    List<Technician> findByAvailable(AvailableStatus available);
    boolean existsByEmpCode(String empCode);
    boolean existsByEmail(String email);
}