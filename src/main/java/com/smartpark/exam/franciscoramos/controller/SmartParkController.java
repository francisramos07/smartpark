package com.smartpark.exam.franciscoramos.controller;

import com.smartpark.exam.franciscoramos.common.dto.ApiResponse;
import com.smartpark.exam.franciscoramos.common.dto.Requests;
import com.smartpark.exam.franciscoramos.common.dto.Responses;
import com.smartpark.exam.franciscoramos.controller.api.ISmartParkController;
import com.smartpark.exam.franciscoramos.service.api.ISmartParkService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class SmartParkController implements ISmartParkController {

    private final ISmartParkService iSmartParkService;

    @Override
    public ApiResponse<Responses.ParkingLotResponse> createLot(@Valid Requests.CreateParkingLot req) {
        return ApiResponse.ok("Parking Lot Saved!",
                new Responses.ParkingLotResponse(iSmartParkService.createLot(req)));
    }

    @Override
    public ApiResponse<List<Responses.ParkingLotResponse>> getAllLots() {
        return ApiResponse.ok("Parking lots retrieved",
                iSmartParkService.getAllLots().stream().map(Responses.ParkingLotResponse::new).toList());
    }

    @Override
    public ApiResponse<Responses.ParkingLotResponse> getLot(String lotId) {
        return ApiResponse.ok("Parking lot retrieved",
                new Responses.ParkingLotResponse(iSmartParkService.getLot(lotId)));
    }

    @Override
    public ApiResponse<List<Responses.ParkingOccupancyResponse>> getParkedVehicles(String lotId) {
        return ApiResponse.ok("Parked Vehicles retrieved",
                iSmartParkService.getParkedVehicles(lotId).stream().map(Responses.ParkingOccupancyResponse::new).toList());
    }

    @Override
    public ApiResponse<Responses.VehicleResponse> regVehicle(@Valid Requests.CreateVehicle req) {
        return ApiResponse.ok("Vehicle Registered!",
                new Responses.VehicleResponse(iSmartParkService.registerVehicle(req)));
    }

    @Override
    public ApiResponse<List<Responses.VehicleResponse>> getAllVehicles() {
        return ApiResponse.ok("Vehicles retrieved",
                iSmartParkService.getAllVehicles().stream().map(Responses.VehicleResponse::new).toList());
    }

    @Override
    public ApiResponse<Responses.ParkingOccupancyResponse> checkIn(@Valid Requests.Park req) {
        return ApiResponse.ok("Vehicle Checked In!",
                new Responses.ParkingOccupancyResponse(iSmartParkService.checkIn(req)));
    }

    @Override
    public ApiResponse<Responses.ParkingOccupancyResponse> checkOut(String plateNo) {
        return ApiResponse.ok("Vehicle Checked Out!",
                new Responses.ParkingOccupancyResponse(iSmartParkService.checkOut(plateNo)));
    }
}
