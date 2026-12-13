package com.smartpark.exam.franciscoramos.service.api;

import com.smartpark.exam.franciscoramos.common.dto.Requests;
import com.smartpark.exam.franciscoramos.common.exception.ConflictException;
import com.smartpark.exam.franciscoramos.common.exception.NotFoundException;
import com.smartpark.exam.franciscoramos.dao.entity.ParkingLot;
import com.smartpark.exam.franciscoramos.dao.entity.ParkingOccupancy;
import com.smartpark.exam.franciscoramos.dao.entity.Vehicle;
import com.smartpark.exam.franciscoramos.dao.repository.ParkingLotRepository;
import com.smartpark.exam.franciscoramos.dao.repository.ParkingOccupancyRepository;
import com.smartpark.exam.franciscoramos.dao.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SmartParkServiceImpl implements ISmartParkService{

    private final ParkingLotRepository parkingLotRepository;
    private final ParkingOccupancyRepository parkingOccupancyRepository;
    private final VehicleRepository vehicleRepository;

    @Override
    public ParkingLot createLot(Requests.CreateParkingLot req) {
        ParkingLot lot = new ParkingLot();
        lot.setLocation(req.location());
        lot.setCapacity(req.capacity());
        lot.setOccupied(0);
        return parkingLotRepository.save(lot);
    }

    @Override
    public List<ParkingLot> getAllLots() {
        return parkingLotRepository.findAll();
    }

    @Override
    public ParkingLot getLot(String lotId) {
        return parkingLotRepository.findLotById(lotId).orElseThrow(
                () -> new NotFoundException("Lot Not Found:" +lotId));
    }

    @Override
    public Vehicle registerVehicle(Requests.CreateVehicle req) {

        if (vehicleRepository.existsById(req.plateNo())) {
            throw new ConflictException("Vehicle already registered: " +req.plateNo());
        }

        Vehicle v = new Vehicle();
        v.setOwnerName(req.ownerName());
        v.setPlateNo(req.plateNo());
        v.setType(req.type());
        return vehicleRepository.save(v);
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    @Transactional
    @Override
    public ParkingOccupancy checkIn(Requests.Park req) {
        ParkingLot lot = parkingLotRepository.findLotById(req.lotId()).orElseThrow(
                () -> new NotFoundException("Lot Not Found: " + req.lotId()));

        if (!vehicleRepository.existsById(req.plateNo())) {
            throw new NotFoundException("Vehicle Not Found: " + req.plateNo());
        }

        if (parkingOccupancyRepository.existsByPlateNoAndExitTimeIsNull(req.plateNo())) {
            throw new ConflictException("Vehicle is already parked: " + req.plateNo());
        }

        addOccupancy(lot);

        ParkingOccupancy occupancy = new ParkingOccupancy();
        occupancy.setLotId(lot.getId());
        occupancy.setPlateNo(req.plateNo());
        occupancy.setEntryTime(OffsetDateTime.now());
        return parkingOccupancyRepository.save(occupancy);
    }

    @Transactional
    @Override
    public ParkingOccupancy checkOut(String plateNo) {
        ParkingOccupancy occupancy = parkingOccupancyRepository.findByPlateNoAndExitTimeIsNull(plateNo)
                .orElseThrow(() -> new ConflictException("Vehicle is not parked: " + plateNo));

        ParkingLot lot = parkingLotRepository.findLotById(occupancy.getLotId()).orElseThrow(
                () -> new NotFoundException("Lot Not Found: " + occupancy.getLotId()));
        removeOccupancy(lot);
        occupancy.setExitTime(OffsetDateTime.now());
        return occupancy;
    }

    @Override
    public List<ParkingOccupancy> getParkedVehicles(String lotId) {
        getLot(lotId);
        return parkingOccupancyRepository.findByLotIdAndExitTimeIsNull(lotId);
    }

    private void addOccupancy(ParkingLot lot) {
        if (lot.getOccupied() >= lot.getCapacity()) {
            throw new ConflictException("Parking lot " + lot.getId() + " is full");
        }
        lot.setOccupied(lot.getOccupied() + 1);
    }

    private void removeOccupancy(ParkingLot lot) {
        if (lot.getOccupied() <= 0) {
            throw new ConflictException("Parking lot " + lot.getId() + " has no occupied spaces");
        }
        lot.setOccupied(lot.getOccupied() - 1);
    }
}
