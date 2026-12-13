package com.key_stone.Entity;

import java.time.LocalDateTime;

import com.key_stone.Enum.AvailableStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="technician")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Technician {
	
	private static final String CreatedAt = null;
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String email;
	private String phone;
	private String specialization;
	private String empCode;
	@Enumerated(EnumType.STRING)
	@Column(name="available")
	private AvailableStatus available;
	private boolean active=true;
	private LocalDateTime createdAt=LocalDateTime.now();
	private String city;
	private String state;
	private String zipCode;
	
	
	private void onCreate() {
		if(createdAt==null) {
			createdAt=LocalDateTime.now();
			
		}
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPhone() {
		return phone;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}


	public String getSpecialization() {
		return specialization;
	}


	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}


	public String getEmpCode() {
		return empCode;
	}


	public void setEmpCode(String empCode) {
		this.empCode = empCode;
	}


	public AvailableStatus getAvailable() {
		return available;
	}


	public void setAvailable(AvailableStatus available) {
		this.available = available;
	}


	public boolean isActive() {
		return active;
	}


	public void setActive(boolean active) {
		this.active = active;
	}


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
	}


	public String getState() {
		return state;
	}


	public void setState(String state) {
		this.state = state;
	}


	public String getZipCode() {
		return zipCode;
	}


	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}
	
}