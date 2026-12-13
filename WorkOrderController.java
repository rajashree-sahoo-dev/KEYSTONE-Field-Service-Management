package com.key_stone.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.key_stone.DTO.WorkOrderDTO;
import com.key_stone.Service.WorkOrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/workorders")
@RequiredArgsConstructor


public class WorkOrderController {

//	 private final WorkOrderService workOrderService = null;
//
//	    @PostMapping("/create")
//	    public ResponseEntity<WorkOrderDTO> createWorkOrder(
//	            @RequestBody WorkOrderDTO workOrder) {
//
//	        return ResponseEntity.ok(
//	                workOrderService.createWorkOrder(workOrder));
//	    }
//
//	    @PutMapping("/update/{id}")
//	    public ResponseEntity<WorkOrderDTO> updateWorkOrder(
//	            @PathVariable Long id,
//	            @RequestBody WorkOrderDTO workOrder) {
//
//	        return ResponseEntity.ok(
//	                workOrderService.updateWorkOrder(id, workOrder));
//	    }
//
//	    @GetMapping("/get/{id}")
//	    public ResponseEntity<WorkOrderDTO> getWorkOrder(
//	            @PathVariable Long id) {
//
//	        return ResponseEntity.ok(
//	                workOrderService.getWorkOrder(id));
//	    }
//
//	    @GetMapping("/getAll")
//	    public ResponseEntity<List<WorkOrderDTO>> getAllWorkOrders() {
//
//	        return ResponseEntity.ok(
//	                workOrderService.getAllWorkOrders());
//	    }
//
//	    @DeleteMapping("/delete/{id}")
//	    public ResponseEntity<String> deleteWorkOrder(
//	            @PathVariable Long id) {
//
//	        workOrderService.deleteWorkOrder(id);
//
//	        return ResponseEntity.ok("WorkOrder deleted successfully");
//	    }
}
