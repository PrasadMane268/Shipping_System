package com.spring_project.Shipping_System.repository;

import com.spring_project.Shipping_System.dto.InventoryViewDto;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface InventoryViewRepository {
    List<InventoryViewDto> getInventoryView(String lpn, String lotNumber, Integer quantity, String item);

}