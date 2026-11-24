package com.spring_project.Shipping_System.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ScannedLPNInfoDto {

    private String strat;
    private String isFullBox;
    private String urgent;
}
