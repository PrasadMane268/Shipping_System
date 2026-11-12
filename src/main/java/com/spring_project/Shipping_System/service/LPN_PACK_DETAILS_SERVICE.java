package com.spring_project.Shipping_System.service;


import com.spring_project.Shipping_System.model.LPN_PACK_DETAILS_DCJ;
import com.spring_project.Shipping_System.model.LpnPackDetailsId;
import com.spring_project.Shipping_System.repository.LPN_INVENTORY_DCJ_Repository;
import com.spring_project.Shipping_System.repository.LPN_PACK_DETAILS_Repository;
import org.hibernate.annotations.SecondaryRow;
import org.springframework.stereotype.Service;

@Service
public class LPN_PACK_DETAILS_SERVICE {

    private final LPN_PACK_DETAILS_Repository lpnPackDetailsRepository;

    public LPN_PACK_DETAILS_SERVICE(LPN_PACK_DETAILS_Repository lpnPackDetailsRepository)
    {
        this.lpnPackDetailsRepository=lpnPackDetailsRepository;
    }

   public String createMasterLPN()
   {

       String MasterLpn=lpnPackDetailsRepository.generateMasterLPN();

       LPN_PACK_DETAILS_DCJ entity=new LPN_PACK_DETAILS_DCJ(); //Table Entity Creation
       LpnPackDetailsId id=new LpnPackDetailsId();             // Composite key creation
       id.setOuterLpn(MasterLpn);                              // for now lpn=null masterLpn= value
       entity.setId(id);                                       //setting Id to entity
       lpnPackDetailsRepository.save(entity);
       return MasterLpn;
   }

}
