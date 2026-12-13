package com.smartpark.exam.franciscoramos.service.api;

import com.smartpark.exam.franciscoramos.common.dto.Requests;
import com.smartpark.exam.franciscoramos.dao.entity.ParkingLot;
import com.smartpark.exam.franciscoramos.dao.entity.ParkingOccupancy;
import com.smartpark.exam.franciscoramos.dao.entity.Vehicle;

import java.util.List;

public interface ISmartParkService {

    /* Parking space */
    ParkingLot createLot(Requests.CreateParkingLot req);
    List<ParkingLot> getAllLots();
    ParkingLot getLot(String lotId);

    /* Vehicle */
    Vehicle registerVehicle(Requests.CreateVehicle req);
    List<Vehicle> getAllVehicles();

    /* Parking Occupancy */
    ParkingOccupancy checkIn(Requests.Park req);
    ParkingOccupancy checkOut(String plateNo);
    List<ParkingOccupancy> getParkedVehicles(String lotId);
}
