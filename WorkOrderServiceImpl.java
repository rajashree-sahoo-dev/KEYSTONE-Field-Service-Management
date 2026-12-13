package com.key_stone.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.key_stone.DTO.WorkOrderDTO;
import com.key_stone.Entity.WorkOrder;
import com.key_stone.Entity.WorkOrderHistory;
import com.key_stone.Repository.WorkOrderRepository;

@Service
public class WorkOrderServiceImpl implements WorkOrderService {

//    private final WorkOrderRepository workOrderRepo;
//
//    public WorkOrderServiceImpl(WorkOrderRepository workOrderRepo) {
//        this.workOrderRepo = workOrderRepo;
//    }
//
//    @Override
//    public WorkOrderDTO createWorkOrder(WorkOrderDTO dto) {
//
//        WorkOrder workOrder = new WorkOrder();
//
//        workOrder.setTitle(dto.getTitle());
//        workOrder.setDescription(dto.getDescription());
//        workOrder.setPriority(dto.getPriority());
//        workOrder.setWorkStatus(dto.getWorkStatus());
//
//        workOrder.setCreatedAt(LocalDateTime.now());
//        workOrder.setSlaDueDate(dto.getSlaDueDate());
//        workOrder.setUpdateedAt(LocalDateTime.now());
//
//        workOrder.setCustomerId(dto.getCustomerId());
//        workOrder.setSiteId(dto.getSiteId());
//        workOrder.setTechnicianId(dto.getTechnicianId());
//
//        WorkOrder saved = workOrderRepo.save(workOrder);
//
//        return mapDTO(saved);
//    }
//
//    @Override
//    public WorkOrderDTO updateWorkOrder(Long id, WorkOrderDTO dto) {
//
//        WorkOrder workOrder = workOrderRepo.findById(id)
//                .orElseThrow(() ->
//                        new RuntimeException("WorkOrder not found"));
//
//        workOrder.setTitle(dto.getTitle());
//        workOrder.setDescription(dto.getDescription());
//        workOrder.setPriority(dto.getPriority());
//        workOrder.setWorkStatus(dto.getWorkStatus());
//        workOrder.setSlaDueDate(dto.getSlaDueDate());
//
//        workOrder.setCustomerId(dto.getCustomerId());
//        workOrder.setSiteId(dto.getSiteId());
//        workOrder.setTechnicianId(dto.getTechnicianId());
//
//        workOrder.setUpdateedAt(LocalDateTime.now());
//
//        WorkOrder updated = workOrderRepo.save(workOrder);
//
//        return mapDTO(updated);
//    }
//
//    @Override
//    public WorkOrderDTO getWorkOrder(Long id) {
//
//        WorkOrder workOrder = workOrderRepo.findById(id)
//                .orElseThrow(() ->
//                        new RuntimeException("WorkOrder not found"));
//
//        return mapDTO(workOrder);
//    }
//
//    @Override
//    public List<WorkOrderDTO> getAllWorkOrders() {
//
//        return workOrderRepo.findAll()
//                .stream()
//                .map(this::mapDTO)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public void deleteWorkOrder(Long id) {
//
//        WorkOrder workOrder = workOrderRepo.findById(id)
//                .orElseThrow(() ->
//                        new RuntimeException("WorkOrder not found"));
//
//        workOrderRepo.delete(workOrder);
//    }
//
//    private WorkOrderDTO mapDTO(WorkOrder workOrder) {
//
//        WorkOrderDTO dto = new WorkOrderDTO();
//        dto.setId(workOrder.getId());
//        dto.setTitle(workOrder.getTitle());
//        dto.setDescription(workOrder.getDescription());
//        dto.setPriority(workOrder.getPriority());
//        dto.setWorkStatus(workOrder.getWorkStatus());
//        dto.setCreatedAt(workOrder.getCreatedAt());
//        dto.setSlaDueDate(workOrder.getSlaDueDate());
//        dto.setUpdateedAt(workOrder.getUpdateedAt());
//        dto.setCustomerId(workOrder.getCustomerId());
//        dto.setSiteId(workOrder.getSiteId());
//        dto.setTechnicianId(workOrder.getTechnicianId());
//        return dto;
//    }
	
	
//	@Transactional
//	public WorkOrderDTO updateWO(Long id,WorkOrderDTO WoDTO) {
//	WorkOrder workOrder=findingWo(id);
//}
//	
//	@Transactional
//	
//	workStatus old Status=wo.getWorkStatus();
//	wo.setTechnicianID(request.getTechnicainID());
//	wo.setWorkStatus(WorkStatus.ASSIGNED);
//	wo.setUpdatedAt(LocalDtaeTime.now());
//	
//	WorkOrder save=workOrderRepo.save(wo);
//	
//	private void workHistory(Long workOrderId,
//			WorkStatus from,
//			WorkStatus to,
//			String performedBy,
//			String note) {
//		WorkOrderHistory history=new workOrderHistoryRepo();
//		history.setWorkOrderId(workOrderId);
//		history.setFromStatus(from);
//		history.setToStatus(to);
//		history.setChangedBy(performedBy);
//		history.setNote(note);
//		history.setChangesAt(LocalDateTime.now());
//		
//		workOrderHistoryRepo.save(history);
//		
//		
//	}
	
}