package com.key_stone.DTO;

import java.time.LocalDateTime;

import com.key_stone.Enum.Priority;
import com.key_stone.Enum.WorkStatus;

//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkOrderDTO {

//	private Long id;
//    private String title;
//    private String description;
//    
//    private Priority priority;
//    private WorkStatus workStatus;
//    private LocalDateTime createdAt;
//    private LocalDateTime slaDueDate;
//    private LocalDateTime updateedAt;
//
//    private Long customerId;
//    private Long siteId;
//    private Long technicianId;
//	public Long getId() {
//		return id;
//	}
//	public void setId(Long id) {
//		this.id = id;
//	}
//	public String getTitle() {
//		return title;
//	}
//	public void setTitle(String title) {
//		this.title = title;
//	}
//	public String getDescription() {
//		return description;
//	}
//	public void setDescription(String description) {
//		this.description = description;
//	}
//	public Priority getPriority() {
//		return priority;
//	}
//	public void setPriority(Priority priority) {
//		this.priority = priority;
//	}
//	public WorkStatus getWorkStatus() {
//		return workStatus;
//	}
//	public void setWorkStatus(WorkStatus workStatus) {
//		this.workStatus = workStatus;
//	}
//	public LocalDateTime getCreatedAt() {
//		return createdAt;
//	}
//	public void setCreatedAt(LocalDateTime createdAt) {
//		this.createdAt = createdAt;
//	}
//	public LocalDateTime getSlaDueDate() {
//		return slaDueDate;
//	}
//	public void setSlaDueDate(LocalDateTime slaDueDate) {
//		this.slaDueDate = slaDueDate;
//	}
//	public LocalDateTime getUpdateedAt() {
//		return updateedAt;
//	}
//	public void setUpdateedAt(LocalDateTime updateedAt) {
//		this.updateedAt = updateedAt;
//	}
//	public Long getCustomerId() {
//		return customerId;
//	}
//	public void setCustomerId(Long customerId) {
//		this.customerId = customerId;
//	}
//	public Long getSiteId() {
//		return siteId;
//	}
//	public void setSiteId(Long siteId) {
//		this.siteId = siteId;
//	}
//	public Long getTechnicianId() {
//		return technicianId;
//	}
//	public void setTechnicianId(Long technicianId) {
//		this.technicianId = technicianId;
//	}
	

	public Long id;
	public String WorkOrderCode;
	public String title;
	public String description;
	public Priority priority;
	public WorkStatus status;
	public Long customerId;
	public Long siteId;
	public Long technicianId;
	public LocalDateTime createdAt;
	public LocalDateTime updatedAt;
	
	
}
