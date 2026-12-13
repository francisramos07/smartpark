package com.smartpark.exam.franciscoramos.common.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.smartpark.exam.franciscoramos.common.VehicleType;
import com.smartpark.exam.franciscoramos.dao.entity.ParkingLot;
import com.smartpark.exam.franciscoramos.dao.entity.ParkingOccupancy;
import com.smartpark.exam.franciscoramos.dao.entity.Vehicle;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@NoArgsConstructor
public final class Responses {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record ParkingLotResponse(String lotId, String location,
                                     Integer capacity, Integer occupied) {
        public ParkingLotResponse(ParkingLot lot) {
            this(lot.getId(), lot.getLocation(), lot.getCapacity(), lot.getOccupied());
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record VehicleResponse(String plateNo, VehicleType type, String ownerName) {
        public VehicleResponse(Vehicle v) {
            this(v.getPlateNo(), v.getType(), v.getOwnerName());
        }
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record ParkingOccupancyResponse(String occupancyId, String lotId, String plateNo,
                                           OffsetDateTime entryTime, OffsetDateTime exitTime) {
        public ParkingOccupancyResponse(ParkingOccupancy o) {
            this(o.getId(), o.getLotId(), o.getPlateNo(), o.getEntryTime(), o.getExitTime());
        }
    }
}
