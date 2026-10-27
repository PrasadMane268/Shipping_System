package com.spring_project.Shipping_System.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class LpnPackDetailsId implements Serializable {

    private String lpn;
    private String outerLpn;
}

