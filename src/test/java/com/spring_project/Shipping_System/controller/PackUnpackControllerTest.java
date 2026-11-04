package com.spring_project.Shipping_System.controller;


import com.spring_project.Shipping_System.service.LPN_PACK_DETAILS_SERVICE;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = PackUnPackController.class)
public class PackUnpackControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LPN_PACK_DETAILS_SERVICE lpnPackDetailsService;

    @Test
    public void TestController() throws Exception {

        when( lpnPackDetailsService.createMasterLPN() ).thenReturn("MLPN0000000001");

        mockMvc.perform(post("/Shipping_System/CreateMasterLPN"))
                .andExpect( status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message")
                        .value("MASTER-LPN-Created Sucessfully"))
                .andExpect(jsonPath("$.data")
                        .value("MLPN0000000001"));

    }

}
