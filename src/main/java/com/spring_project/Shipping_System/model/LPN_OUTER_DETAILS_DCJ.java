package com.spring_project.Shipping_System.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity(name="LPN_OUTER_DETAILS_DCJ")
public class LPN_OUTER_DETAILS_DCJ {

    @Id
    @Column(name="Outer_LPN" )
    String Outer_LPN;

    @Column(name="weight")
    int Weight;

    @Column(name="ispacked")
    Character IsPacked;

    @Column(name="CREATION_DATE")
    LocalDate CREATION_DATE;

    @Column(name="CREATED_BY")
    String CreatedBy;

    @Column(name="LAST_UPDATE_DATE")
    LocalDate LAST_UPDATE_DATE;

    @Column(name="LAST_UPDATED_BY")
    String LastUpdatedBy;

}
