package com.spring_project.Shipping_System.repository;

import com.spring_project.Shipping_System.dto.ScannedLPNInfoDto;
import com.spring_project.Shipping_System.model.LPN_INVENTORY_DCJ;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LPN_INVENTORY_DCJ_Repository extends JpaRepository<LPN_INVENTORY_DCJ,String> {


    @Query(value = "select distinct decode(a.lic_type,'JP_STRAT','Y','N') strat," +
            "is_full_box,urgent from lpn_inventory_dcj a where a.lpn = :LPN", nativeQuery = true )
    Object[] getScannedLpnInformation(@Param("LPN") String lpn);
}
