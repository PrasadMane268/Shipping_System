package com.spring_project.Shipping_System.repository;

import com.spring_project.Shipping_System.dto.InventoryViewDto;
import com.spring_project.Shipping_System.model.LPN_INVENTORY_DCJ;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import java.util.List;
public interface InventoryViewRepository extends Repository<LPN_INVENTORY_DCJ, String> {

    @Query(value = """
        SELECT 
            a.lpn,
            a.lot_number,
            a.item,
            a.quantity,
            (SELECT MAX(outer_lpn) FROM lpn_pack_details_dcj aa WHERE aa.lpn = a.lpn) AS coo,
            (SELECT MAX(shipment) 
             FROM shipment_pack_details_dcj aa, lpn_pack_details_dcj bb 
             WHERE aa.outer_lpn = bb.outer_lpn AND bb.lpn = a.lpn) AS cof,
            a.eccn || '/' || a.us_eccn AS eccn,
            a.hts || '/' || a.hts_jp AS hts,
            a.lic || '/' || a.lic_type || '--' || a.urgent AS lic,
            a.ucost,
            NVL(a.is_full_box, '-') AS is_full_box
        FROM lpn_inventory_dcj a
        WHERE NOT EXISTS (
            SELECT 1 FROM shipped_lpns_dcj aa WHERE aa.lpn = a.lpn
        )
        """, nativeQuery = true)
    List<InventoryViewDto> fetchInventoryView();
}

