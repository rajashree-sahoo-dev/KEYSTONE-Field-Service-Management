package com.key_stone.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.key_stone.Entity.WorkOrder;
public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {

}
