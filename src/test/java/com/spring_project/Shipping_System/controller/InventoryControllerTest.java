package com.spring_project.Shipping_System.controller;


import com.spring_project.Shipping_System.dto.InventoryViewDto;
import com.spring_project.Shipping_System.service.LPN_INVENTORY_DCJ_Service;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = InventoryController.class)
public class InventoryControllerTest {


    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LPN_INVENTORY_DCJ_Service lpnInventoryDcjService;

    @Test
    void testGetInventoryReturnsData() throws Exception {
        InventoryViewDto dto = new InventoryViewDto(
                "LPN123", "LOT1", "ITEM1", BigDecimal.valueOf(10),
                "COO1", "COF1", "ECCN1", "HTS1", "LIC1",
                BigDecimal.valueOf(100), "Y"
        );

        Mockito.when(lpnInventoryDcjService.getInventoryView("LPN123",null,null,null)).thenReturn(List.of(dto));

        mockMvc.perform(get("/Shipping_System/Inventory"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].lpn").value("LPN123"));

    }

    }
