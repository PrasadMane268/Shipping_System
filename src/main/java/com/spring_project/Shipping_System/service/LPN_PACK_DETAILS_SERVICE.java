package com.spring_project.Shipping_System.service;


import com.spring_project.Shipping_System.dto.ScannedLPNInfoDto;
import com.spring_project.Shipping_System.model.LPN_OUTER_DETAILS_DCJ;
import com.spring_project.Shipping_System.model.LPN_PACK_DETAILS_DCJ;
import com.spring_project.Shipping_System.model.LpnPackDetailsId;
import com.spring_project.Shipping_System.repository.LPN_INVENTORY_DCJ_Repository;
import com.spring_project.Shipping_System.repository.LPN_OUTER_DETAILS_Repository;
import com.spring_project.Shipping_System.repository.LPN_PACK_DETAILS_Repository;
import org.hibernate.annotations.SecondaryRow;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class LPN_PACK_DETAILS_SERVICE {

    private final LPN_PACK_DETAILS_Repository lpnPackDetailsRepository;
    private final LPN_INVENTORY_DCJ_Repository lpnInventoryDcjRepository;
    private final  LPN_OUTER_DETAILS_Repository lpnOuterDetailsRepository;

    public LPN_PACK_DETAILS_SERVICE(LPN_PACK_DETAILS_Repository lpnPackDetailsRepository, LPN_INVENTORY_DCJ_Repository lpnInventoryDcjRepository, LPN_OUTER_DETAILS_Repository lpnOuterDetailsRepository)
    {
        this.lpnPackDetailsRepository=lpnPackDetailsRepository;
        this.lpnInventoryDcjRepository = lpnInventoryDcjRepository;
        this.lpnOuterDetailsRepository = lpnOuterDetailsRepository;
    }

    @Transactional
   public String createMasterLPN()
   {
      // saving entity for LPN_PACK_DETAILS_DCJ
       String MasterLpn=lpnPackDetailsRepository.generateMasterLPN();
       /*


       LPN_PACK_DETAILS_DCJ entity=new LPN_PACK_DETAILS_DCJ(); //Table Entity Creation
       LpnPackDetailsId id=new LpnPackDetailsId();             // Composite key creation
       id.setOuterLpn(MasterLpn);                              // for now lpn=null masterLpn= value
       entity.setId(id);                                       //setting Id to entity
       entity.setCreationDate(LocalDate.now() );
       lpnPackDetailsRepository.save(entity);

        */

      //SAVING ENTITY FOR LPN_OUTER_DETAILS_DCJ

       LPN_OUTER_DETAILS_DCJ lpnOuterDetailsDcj_entity=new LPN_OUTER_DETAILS_DCJ();
       lpnOuterDetailsDcj_entity.setOuter_LPN(MasterLpn);
       lpnOuterDetailsDcj_entity.setIsPacked(null);
       lpnOuterDetailsDcj_entity.setCreatedBy("USER");
       lpnOuterDetailsDcj_entity.setCREATION_DATE(LocalDate.now());
       lpnOuterDetailsDcj_entity.setLastUpdatedBy(null);
       lpnOuterDetailsDcj_entity.setLAST_UPDATE_DATE(null);

       lpnOuterDetailsRepository.save(lpnOuterDetailsDcj_entity);
       return MasterLpn;
   }

   public void validation(String lpn,String MasterLpn,String Urgent, String IsFullBox)
   {

       // Fetch lpn information from DB

      Object[] obj1= lpnInventoryDcjRepository.getScannedLpnInformation(lpn);
      // getScannedLpnInformation returns array of array means Object[] contains array of Object i.e Object[]
       System.out.println(Arrays.deepToString(obj1));
      // As we need used distinct function and there will be one row means first Object array we will need
       Object[] obj1New=(Object[]) obj1[0];
       ScannedLPNInfoDto scannedLPNInfoDto=validateScannedLPNExist(obj1New);
       System.out.println("LPN exist");

       //validation1 FrontEnd data Match
       Validation1(scannedLPNInfoDto,Urgent,IsFullBox);

       //validation2
       Object[] obj2= lpnPackDetailsRepository.getScannedMAsterLpnInformation(MasterLpn);
       System.out.println(Arrays.deepToString(obj2));
       String OuterLpn_strat="";
       String OuterLpn_urgent="";
       if (obj2.length==0  )
       {
           OuterLpn_strat="";
           OuterLpn_urgent="";
       }
       else {
       Object[] obj2New=(Object[]) obj2[0];

        OuterLpn_strat=obj2New[0].toString() ;
        OuterLpn_urgent=obj2New[2].toString();
       }
       System.out.println("OuterLpn_strat"+ OuterLpn_strat );
       System.out.println("OuterLpn_urgent"+OuterLpn_urgent);

       if(OuterLpn_strat.equalsIgnoreCase("") && OuterLpn_urgent.equalsIgnoreCase("") )
       {
           System.out.println("Given LPN has Strat as "+ scannedLPNInfoDto.getStrat()+" and Urgency is :"+ scannedLPNInfoDto.getUrgent()  );
           System.out.println("Validation2 Passed- New LPN");
       }
       else {

           if( ! OuterLpn_strat.equalsIgnoreCase(scannedLPNInfoDto.getStrat()) &&  ! scannedLPNInfoDto.getStrat().equalsIgnoreCase("")  )
           {
               if( scannedLPNInfoDto.getStrat().equalsIgnoreCase("Y"))
                   throw new RuntimeException("This is STRAT item Cannot MIX");
               else
                   throw new RuntimeException("This is Non-STRAT item Cannot MIX");

           }else
               if( ! OuterLpn_urgent.equalsIgnoreCase(scannedLPNInfoDto.getUrgent()) && ! scannedLPNInfoDto.getUrgent().equalsIgnoreCase("")  ) {
                   if (scannedLPNInfoDto.getUrgent().equalsIgnoreCase("Y"))
                       throw new RuntimeException("This is Urgent item Cannot MIX");
                   else
                       throw new RuntimeException("This is Not Urgent item Cannot MIX");
               }
           System.out.println("Validation2 Passed-Adding this LPN");
       }
       //validation 3
       if (  lpnPackDetailsRepository.CheckIfLPNisAlreadyPacked(lpn)>0)
       {
           LPN_PACK_DETAILS_DCJ lpnPackDetailsDcj=new LPN_PACK_DETAILS_DCJ();
           LpnPackDetailsId lpnPackDetailsId=new LpnPackDetailsId(lpn,MasterLpn );
           lpnPackDetailsDcj.setId(lpnPackDetailsId);

           lpnPackDetailsRepository.save(lpnPackDetailsDcj);
           System.out.println("LPN has been added successfully");
       }
           else
               throw new RuntimeException("LPN Not Exist or Already Packed");


   }

    private void Validation1(ScannedLPNInfoDto scannedLPNInfoDto, String urgent, String isFullBox) {

        if(  ! scannedLPNInfoDto.getUrgent().equalsIgnoreCase(urgent)  )
        {
            if( urgent.equalsIgnoreCase("Y"))
                throw new RuntimeException("This is urgent item Cannot MIX");
            else
                throw new RuntimeException("This is Not urgent item Cannot MIX");

        }
        if(  ! scannedLPNInfoDto.getIsFullBox() .equalsIgnoreCase(isFullBox)  )
        {
            if( isFullBox.equalsIgnoreCase("Y"))
                throw new RuntimeException("This is Full Box item Cannot MIX");
            else
                throw new RuntimeException("This is Not Not Full Box item Cannot MIX");

        }
        System.out.println("Validation1 Passed");

    }

    private ScannedLPNInfoDto validateScannedLPNExist( Object[]  obj )
   {
       ScannedLPNInfoDto DTO;
       if(obj==null )
           throw new RuntimeException("LPN not exist");
       else {
            DTO=new ScannedLPNInfoDto();
       DTO.setStrat(obj[0].toString()  );
       DTO.setIsFullBox(obj[1].toString()  );
       DTO.setUrgent(obj[2].toString());  }
       return DTO;
   }

   public List<String> getMasterLpnList(String MasterLPN)
   {
       return lpnPackDetailsRepository.getMasterLPNList(MasterLPN);
   }

   @Transactional
   public String DeleteLPNfromMasterLPN(String MasterLPN,String LPN)
   {
       LpnPackDetailsId Key=new LpnPackDetailsId(LPN,MasterLPN);
       lpnPackDetailsRepository.deleteById(Key);
       System.out.println("LPN has been Unpacked Successfully");
       return "LPN has been Unpacked Successfully";
   }


}
