package com.spring_project.Shipping_System.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class InventoryViewDto {
    private String lpn;
    private String lotNumber;
    private String item;
    private BigDecimal quantity;
    private String coo;
    private String cof;
    private String eccn;
    private String hts;
    private String lic;
    private BigDecimal  ucost;
    private String isFullBox;

    // Constructor
    public InventoryViewDto(String lpn, String lotNumber, String item, BigDecimal  quantity,
                            String coo, String cof, String eccn, String hts, String lic,
                            BigDecimal  ucost, String isFullBox) {
        this.lpn = lpn;
        this.lotNumber = lotNumber;
        this.item = item;
        this.quantity = quantity;
        this.coo = coo;
        this.cof = cof;
        this.eccn = eccn;
        this.hts = hts;
        this.lic = lic;
        this.ucost = ucost;
        this.isFullBox = isFullBox;
    }
}
