package com.spring_project.Shipping_System.repository;

import com.spring_project.Shipping_System.model.LPN_PACK_DETAILS_DCJ;
import com.spring_project.Shipping_System.model.LpnPackDetailsId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface LPN_PACK_DETAILS_Repository  extends JpaRepository<LPN_PACK_DETAILS_DCJ, LpnPackDetailsId> {

    @Query(value = "Select 'MLPN'||lpad(lpn_outer_SEQ.nextval,10,0) lpn from dual",nativeQuery = true) //nativeQuery true means- its actual table name from DB used
    String generateMasterLPN();


    @Query(value = "select distinct decode(a.lic_type,'JP_STRAT','Y','N') strat," +
            "is_full_box,urgent from lpn_inventory_dcj a,lpn_pack_details_dcj b where a.lpn = b.lpn and b.outer_lpn=:OUTER_LPN", nativeQuery = true )
    Object[] getScannedMAsterLpnInformation(@Param("OUTER_LPN") String OUTER_LPN);


    @Query( value = "select count(*) from lpn_inventory_dcj a where a.lpn=:LPN and not exists ( select 1 from lpn_pack_details_dcj b where " +
            "a.lpn=b.lpn)", nativeQuery = true)
    int CheckIfLPNisAlreadyPacked(@Param("LPN") String LPN);


    @Query(value="select lpn from lpn_pack_details_dcj where outer_lpn=:OUTER_LPN",nativeQuery = true)
    List<String> getMasterLPNList( @Param("OUTER_LPN") String OUTER_LPN );



}
