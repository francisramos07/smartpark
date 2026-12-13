package com.smartpark.exam.franciscoramos.dao.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.Pattern;

import java.time.OffsetDateTime;

@Entity
@Table(name = "parking_occupancy")
@Getter
@Setter
public class ParkingOccupancy {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="occupancy_id", nullable = false)
    private String id;

    @Column(name = "lot_id", length = 50, nullable = false)
    private String lotId;

    @Pattern(regexp = "^[A-Za-z0-9-]+$")
    @Column(name = "license_plate", length = 20, nullable = false)
    private String plateNo;

    private OffsetDateTime entryTime;
    private OffsetDateTime exitTime;
}
