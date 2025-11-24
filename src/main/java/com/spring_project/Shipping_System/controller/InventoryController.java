package com.spring_project.Shipping_System.controller;

import com.spring_project.Shipping_System.dto.InventoryViewDto;
import com.spring_project.Shipping_System.model.LPN_INVENTORY_DCJ;
import com.spring_project.Shipping_System.service.LPN_INVENTORY_DCJ_Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/Shipping_System")
public class InventoryController {

    private final LPN_INVENTORY_DCJ_Service service;

    public InventoryController(LPN_INVENTORY_DCJ_Service service) {
        this.service = service;
    }

    @GetMapping("/Inventory")
    public List<InventoryViewDto> getInventory() {
        return service.getInventoryView();
    }
}

