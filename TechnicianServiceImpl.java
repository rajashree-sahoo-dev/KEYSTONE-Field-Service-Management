package com.key_stone.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.key_stone.Entity.Technician;
import com.key_stone.Enum.AvailableStatus;
import com.key_stone.Repository.TechnicianRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TechnicianServiceImpl implements TechnicianService{
	
	@Autowired
	private TechnicianRepository technicianRepo;
	
	@Transactional
	public Technician createTechnician(Technician technician) {
		
		if(technicianRepo.existsByEmpCode(technician.getEmpCode())) {
			throw new RuntimeException("Emp code already exits");	
		}
		
		if(technicianRepo.existsByEmail(technician.getEmail())) {
			throw new RuntimeException("Emp email already exist");
		}
		
		technician.setId(null);
		// keep the incoming active value; default remains true if request does not send it
		if (technician == null) {
			throw new RuntimeException("Technician data is required");
		}
		
		if (technician.getAvailable() == null) {
			technician.setAvailable(AvailableStatus.AVAILABLE);
		}
		
		return technicianRepo.save(technician);
		
	}
	
	@Transactional(readOnly=true)
	 public Technician getTechnician(Long id) {
		return technicianRepo.findById(id).orElseThrow(()->new RuntimeException("Technician not found:"+id));
	}

	@Transactional(readOnly=true)
	 public List<Technician> getAllTechnician(){
		return technicianRepo.findAll();
	}
	
	
	@Transactional
	 public Technician updateTechnician(Long id, Technician technicians) {
		Technician existing=getTechnician(id);
		
//		if(!existing.getEmail().equalsIgnoreCase(technicians.getEmail()&&technicianRepo.existByEmail(technicianRepo.existByEmail(null)))) {
//			throw new RuntimeException("Email already exist");
//		}
		
		existing.setName(technicians.getName());
		existing.setEmail(technicians.getEmail());
		existing.setPhone(technicians.getPhone());
		existing.setSpecialization(technicians.getSpecialization());
		existing.setAvailable(technicians.getAvailable());
		existing.setCity(technicians.getCity());
		existing.setState(technicians.getState());
		existing.setZipCode(technicians.getZipCode());
		existing.setActive(technicians.isActive());
		
		return technicianRepo.save(existing);
		
	}
	
	
	@Override
	public void setTechnicianDetails(
	        Technician technician,
	        String specialization,
	        String state,
	        String zipCode) {

	    technician.setSpecialization(specialization);
	    technician.setState(state);
	    technician.setZipCode(zipCode);

	    technicianRepo.save(technician);
	}
	
	@Override
	public Technician getTechnicianDetails(Long id) {
	    return technicianRepo.findById(id)
	            .orElseThrow(() ->
	                    new RuntimeException("Technician not found: " + id));
	}
	
	
	@Transactional
	public void deleteTechnician(Long id) {
		Technician technician = getTechnician(id);
		technicianRepo.delete(technician);
	}

}