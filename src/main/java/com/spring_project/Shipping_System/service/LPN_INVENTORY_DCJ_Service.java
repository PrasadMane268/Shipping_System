package com.spring_project.Shipping_System.service;

import com.spring_project.Shipping_System.dto.InventoryViewDto;
import com.spring_project.Shipping_System.model.LPN_INVENTORY_DCJ;
import com.spring_project.Shipping_System.repository.InventoryViewRepository;
import com.spring_project.Shipping_System.repository.LPN_INVENTORY_DCJ_Repository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LPN_INVENTORY_DCJ_Service {

    private final LPN_INVENTORY_DCJ_Repository repository;
    private final InventoryViewRepository inventoryViewRepository;

    public LPN_INVENTORY_DCJ_Service(LPN_INVENTORY_DCJ_Repository repository,InventoryViewRepository inventoryViewRepository) {
        this.repository = repository;
        this.inventoryViewRepository=inventoryViewRepository;
    }

    public List<LPN_INVENTORY_DCJ> getAllInventory() {
        return repository.findAll();
    }
    public List<InventoryViewDto> getInventoryView(String lpn, String lotNumber, Integer quantity, String item) {
        return inventoryViewRepository.getInventoryView(lpn,lotNumber,quantity,item);
    }

}
