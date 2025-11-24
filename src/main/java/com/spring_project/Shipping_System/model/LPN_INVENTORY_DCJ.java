package com.spring_project.Shipping_System.model;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "LPN_INVENTORY_DCJ")
public class LPN_INVENTORY_DCJ {

    @Id
    @Column(name = "LPN")
    private String lpn;

    @Column(name = "LOT_NUMBER")
    private String lotNumber;

    @Column(name = "QUANTITY")
    private Integer quantity;

    @Column(name = "ITEM")
    private String item;

    @Column(name = "LIC")
    private String lic;

    @Column(name = "ECCN")
    private String eccn;

    @Column(name = "UCOST")
    private Double ucost;

    @Column(name = "HTS")
    private String hts;

    @Column(name = "HTS_JP")
    private String htsJp;

    @Column(name = "HTS_DESC")
    private String htsDesc;

    @Column(name = "LIC_TYPE")
    private String licType;

    @Column(name = "COF")
    private String cof;

    @Column(name = "COO")
    private String coo;

    @Column(name = "IS_FULL_BOX")
    private String isFullBox;

    @Column(name = "US_ECCN")
    private String usEccn;

    @Column(name = "URGENT")
    private String urgent;

    @Column(name = "MA")
    private String ma;
}