package com.smartpark.exam.franciscoramos.controller.api;

import com.smartpark.exam.franciscoramos.common.dto.ApiResponse;
import com.smartpark.exam.franciscoramos.common.dto.Requests;
import com.smartpark.exam.franciscoramos.common.dto.Responses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api")
public interface ISmartParkController {

    /* Parking Lot */
    @PostMapping("/lots")
    @ResponseStatus(HttpStatus.CREATED)
    ApiResponse<Responses.ParkingLotResponse> createLot(@Valid @RequestBody Requests.CreateParkingLot req);

    @GetMapping("/lots")
    ApiResponse<List<Responses.ParkingLotResponse>> getAllLots();

    @GetMapping("/lots/{lotId}")
    ApiResponse<Responses.ParkingLotResponse> getLot(@PathVariable String lotId);

    @GetMapping("/lots/{lotId}/vehicles")
    ApiResponse<List<Responses.ParkingOccupancyResponse>> getParkedVehicles(@PathVariable String lotId);

    /* Vehicles */
    @PostMapping("/vehicles")
    ApiResponse<Responses.VehicleResponse> regVehicle(@Valid @RequestBody Requests.CreateVehicle req);
    @GetMapping("/vehicles")
    ApiResponse<List<Responses.VehicleResponse>> getAllVehicles();

    /* Parking Occupancy */
    @PostMapping("/check-in")
    ApiResponse<Responses.ParkingOccupancyResponse> checkIn(@Valid @RequestBody Requests.Park req);
    @PostMapping("/check-out/{plateNo}")
    ApiResponse<Responses.ParkingOccupancyResponse> checkOut(@PathVariable String plateNo);

}
