package com.smartpark.exam.franciscoramos.dao.entity;

import com.smartpark.exam.franciscoramos.common.VehicleType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "vehicle")
@Getter
@Setter
public class Vehicle {

    @Id
    private String plateNo;

    @Enumerated(EnumType.STRING)
    private VehicleType type;

    private String ownerName;
}
