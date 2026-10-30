package com.spring_project.Shipping_System.repository;

import com.spring_project.Shipping_System.model.LPN_PACK_DETAILS_DCJ;
import com.spring_project.Shipping_System.model.LpnPackDetailsId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface LPN_PACK_DETAILS_Repository  extends JpaRepository<LPN_PACK_DETAILS_DCJ, LpnPackDetailsId> {

    @Query(value = "Select 'MLPN'||lpad(lpn_outer_SEQ.nextval,10,0) lpn from dual",nativeQuery = true) //nativeQuery true means- its actual table name from DB used
    String generateMasterLPN();
}
