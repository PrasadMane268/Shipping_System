package com.spring_project.Shipping_System.service;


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
       return lpnPackDetailsRepository.generateMasterLPN();
   }

}
