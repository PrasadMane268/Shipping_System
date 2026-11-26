package com.spring_project.Shipping_System.controller;


import com.spring_project.Shipping_System.dto.ApiResponse;
import com.spring_project.Shipping_System.repository.LPN_PACK_DETAILS_Repository;
import com.spring_project.Shipping_System.service.LPN_INVENTORY_DCJ_Service;
import com.spring_project.Shipping_System.service.LPN_PACK_DETAILS_SERVICE;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Shipping_System")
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
         return ResponseEntity.ok(new ApiResponse<>(Boolean.TRUE,  "LPN added Sucessfully",""+MasterLPN+""+LPN));
    }
}
