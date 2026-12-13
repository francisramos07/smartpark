package com.smartpark.exam.franciscoramos.service;

import com.smartpark.exam.franciscoramos.common.VehicleType;
import com.smartpark.exam.franciscoramos.common.dto.Requests;
import com.smartpark.exam.franciscoramos.common.exception.ConflictException;
import com.smartpark.exam.franciscoramos.common.exception.NotFoundException;
import com.smartpark.exam.franciscoramos.dao.entity.ParkingLot;
import com.smartpark.exam.franciscoramos.dao.entity.ParkingOccupancy;
import com.smartpark.exam.franciscoramos.dao.repository.ParkingLotRepository;
import com.smartpark.exam.franciscoramos.dao.repository.ParkingOccupancyRepository;
import com.smartpark.exam.franciscoramos.dao.repository.VehicleRepository;
import com.smartpark.exam.franciscoramos.service.api.SmartParkServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.AdditionalAnswers.returnsFirstArg;

@ExtendWith(MockitoExtension.class)
class SmartParkServiceImplTest {

    private static final String LOT_ID = "lot-1";
    private static final String PLATE = "ABC-1234";

    @Mock
    private ParkingLotRepository parkingLotRepository;

    @Mock
    private ParkingOccupancyRepository parkingOccupancyRepository;

    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private SmartParkServiceImpl service;

    @Test
    void createLot_startsWithZeroOccupied() {
        when(parkingLotRepository.save(any(ParkingLot.class))).then(returnsFirstArg());

        ParkingLot lot = service.createLot(new Requests.CreateParkingLot("Mall", 10));

        assertThat(lot.getLocation()).isEqualTo("Mall");
        assertThat(lot.getCapacity()).isEqualTo(10);
        assertThat(lot.getOccupied()).isZero();
    }

    @Test
    void getLot_unknownId_throwsNotFound() {
        when(parkingLotRepository.findLotById("missing")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getLot("missing"))
                .isInstanceOf(NotFoundException.class);
    }

    @Test
    void registerVehicle_duplicatePlate_throwsConflict() {
        when(vehicleRepository.existsById(PLATE)).thenReturn(true);

        assertThatThrownBy(() -> service.registerVehicle(
                new Requests.CreateVehicle(PLATE, VehicleType.CAR, "Juan Dela Cruz")))
                .isInstanceOf(ConflictException.class);
        verify(vehicleRepository, never()).save(any());
    }

    @Test
    void checkIn_addsOccupancy() {
        ParkingLot lot = lot(5, 2);
        when(parkingLotRepository.findLotById(LOT_ID)).thenReturn(Optional.of(lot));
        when(vehicleRepository.existsById(PLATE)).thenReturn(true);
        when(parkingOccupancyRepository.existsByPlateNoAndExitTimeIsNull(PLATE)).thenReturn(false);
        when(parkingOccupancyRepository.save(any(ParkingOccupancy.class))).then(returnsFirstArg());

        ParkingOccupancy occupancy = service.checkIn(new Requests.Park(LOT_ID, PLATE));

        assertThat(lot.getOccupied()).isEqualTo(3);
        assertThat(occupancy.getLotId()).isEqualTo(LOT_ID);
        assertThat(occupancy.getPlateNo()).isEqualTo(PLATE);
        assertThat(occupancy.getEntryTime()).isNotNull();
        assertThat(occupancy.getExitTime()).isNull();
    }

    @Test
    void checkIn_fullLot_throwsConflict() {
        ParkingLot lot = lot(2, 2);
        when(parkingLotRepository.findLotById(LOT_ID)).thenReturn(Optional.of(lot));
        when(vehicleRepository.existsById(PLATE)).thenReturn(true);
        when(parkingOccupancyRepository.existsByPlateNoAndExitTimeIsNull(PLATE)).thenReturn(false);

        assertThatThrownBy(() -> service.checkIn(new Requests.Park(LOT_ID, PLATE)))
                .isInstanceOf(ConflictException.class)
                .hasMessageContaining("is full");
        assertThat(lot.getOccupied()).isEqualTo(2);
    }

    @Test
    void checkIn_alreadyParked_throwsConflict() {
        when(parkingLotRepository.findLotById(LOT_ID)).thenReturn(Optional.of(lot(5, 1)));
        when(vehicleRepository.existsById(PLATE)).thenReturn(true);
        when(parkingOccupancyRepository.existsByPlateNoAndExitTimeIsNull(PLATE)).thenReturn(true);

        assertThatThrownBy(() -> service.checkIn(new Requests.Park(LOT_ID, PLATE)))
                .isInstanceOf(ConflictException.class)
                .hasMessageContaining("already parked");
    }

    @Test
    void checkIn_unknownVehicle_throwsNotFound() {
        when(parkingLotRepository.findLotById(LOT_ID)).thenReturn(Optional.of(lot(5, 1)));
        when(vehicleRepository.existsById(PLATE)).thenReturn(false);

        assertThatThrownBy(() -> service.checkIn(new Requests.Park(LOT_ID, PLATE)))
                .isInstanceOf(NotFoundException.class);
    }

    @Test
    void checkOut_removesOccupancyAndSetsExitTime() {
        ParkingLot lot = lot(5, 3);
        ParkingOccupancy parked = new ParkingOccupancy();
        parked.setLotId(LOT_ID);
        parked.setPlateNo(PLATE);
        parked.setEntryTime(OffsetDateTime.now().minusHours(1));
        when(parkingOccupancyRepository.findByPlateNoAndExitTimeIsNull(PLATE)).thenReturn(Optional.of(parked));
        when(parkingLotRepository.findLotById(LOT_ID)).thenReturn(Optional.of(lot));

        ParkingOccupancy occupancy = service.checkOut(PLATE);

        assertThat(lot.getOccupied()).isEqualTo(2);
        assertThat(occupancy.getExitTime()).isNotNull();
    }

    @Test
    void checkOut_notParked_throwsConflict() {
        when(parkingOccupancyRepository.findByPlateNoAndExitTimeIsNull(PLATE)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.checkOut(PLATE))
                .isInstanceOf(ConflictException.class)
                .hasMessageContaining("not parked");
    }

    private ParkingLot lot(int capacity, int occupied) {
        ParkingLot lot = new ParkingLot();
        lot.setId(LOT_ID);
        lot.setLocation("Mall");
        lot.setCapacity(capacity);
        lot.setOccupied(occupied);
        return lot;
    }
}
