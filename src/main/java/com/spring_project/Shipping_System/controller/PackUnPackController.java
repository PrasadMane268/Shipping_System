package com.spring_project.Shipping_System.controller;


import com.spring_project.Shipping_System.dto.ApiResponse;
import com.spring_project.Shipping_System.repository.LPN_PACK_DETAILS_Repository;
import com.spring_project.Shipping_System.service.LPN_INVENTORY_DCJ_Service;
import com.spring_project.Shipping_System.service.LPN_PACK_DETAILS_SERVICE;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Shipping_System/Pack-UnPack")
public class PackUnPackController {


    private final LPN_PACK_DETAILS_SERVICE lpnPackDetailsService;

    public PackUnPackController(LPN_PACK_DETAILS_SERVICE lpnPackDetailsService) {
        this.lpnPackDetailsService = lpnPackDetailsService;
    }

    @PostMapping("/CreateMasterLPN")
    public ResponseEntity<ApiResponse<?>> createMasterLPN()
    {
        String MasterLPN= lpnPackDetailsService.createMasterLPN();
        return ResponseEntity.ok(new ApiResponse<>(Boolean.TRUE,"MASTER-LPN-Created Successfully1",MasterLPN));

    }

    @PostMapping("/ScanInnerLPN")
    public ResponseEntity<ApiResponse<?>> scanInnerLPN(
            @RequestParam() String MasterLPN, @RequestParam() String LPN,
            @RequestParam() String Urgent, @RequestParam() String IsFullBox   )
    {
         lpnPackDetailsService.validation(LPN,MasterLPN,Urgent,IsFullBox);
         return ResponseEntity.ok(new ApiResponse<>(Boolean.TRUE,  "LPN added Successfully",""+MasterLPN+""+LPN));
    }

    @GetMapping("/MasterLPN")
    public ResponseEntity<ApiResponse<?>> GetLPNList( @RequestParam() String MasterLPN)
    {
       return ResponseEntity.ok(new ApiResponse<>(Boolean.TRUE,"List of LPNs", lpnPackDetailsService.getMasterLpnList(MasterLPN)));
    }

    @DeleteMapping("/DeleteLPN/MasterLPN/{masterlpn}/LPN/{lpn}")
    public ResponseEntity< ApiResponse<?>> deleteLPN(  @PathVariable String masterlpn, @PathVariable String lpn   )
    {
        lpnPackDetailsService.DeleteLPNfromMasterLPN(masterlpn,lpn);
       return ResponseEntity.ok( new ApiResponse<>(Boolean.TRUE, "LPN is removed", masterlpn+" "+lpn ) );
    }

}
