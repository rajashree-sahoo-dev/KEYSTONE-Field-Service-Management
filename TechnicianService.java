package com.key_stone.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.key_stone.Entity.Technician;

public interface TechnicianService {
	public Technician createTechnician(Technician technician);
    public Technician getTechnician(Long id);
    public List<Technician> getAllTechnician();
    public Technician updateTechnician(Long id, Technician technicians);
    public void deleteTechnician(Long id);
    
    public void setTechnicianDetails(
            Technician technician,
            String specialization,
            String state,
            String zipCode
    );

    public Technician getTechnicianDetails(Long id);
}
