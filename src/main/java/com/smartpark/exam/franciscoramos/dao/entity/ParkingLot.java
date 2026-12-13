package com.smartpark.exam.franciscoramos.dao.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "parking_lot")
@Getter
@Setter
public class ParkingLot {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="lot_id", length = 50, nullable = false)
    private String id;

    private String location;
    private Integer capacity;
    private Integer occupied;

}
