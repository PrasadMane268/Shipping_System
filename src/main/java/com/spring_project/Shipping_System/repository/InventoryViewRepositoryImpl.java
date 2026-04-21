package com.spring_project.Shipping_System.repository;

import com.spring_project.Shipping_System.dto.InventoryViewDto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public class InventoryViewRepositoryImpl implements InventoryViewRepository   {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<InventoryViewDto> getInventoryView(String lpn, String lotNumber, Integer quantity, String item) {

        StringBuilder sql = new StringBuilder("""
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
        """);
        if(lpn!=null) sql.append(" AND a.lpn = :lpn");
        if (lotNumber != null) sql.append(" AND a.lot_number = :lotNumber");
        if (quantity != null) sql.append(" AND a.quantity = :quantity");
        if (item != null) sql.append(" AND a.item = :item");

        var query = entityManager.createNativeQuery(sql.toString());

        if (lpn != null) query.setParameter("lpn", lpn);
        if (lotNumber != null) query.setParameter("lotNumber", lotNumber);
        if (quantity != null) query.setParameter("quantity", quantity);
        if (item != null) query.setParameter("item", item);


        @SuppressWarnings("unchecked")
        List<Object[]> rows = query.getResultList();
       return  rows.stream().map(row -> new InventoryViewDto(
                (String) row[0],
                (String) row[1],
                (String) row[2],
                ((BigDecimal) row[3]),
                (String) row[4],
                (String) row[5],
                (String) row[6],
                (String) row[7],
                (String) row[8],
                ((BigDecimal) row[9]),
                (String) row[10]
        )).toList();
    }
}
