package com.smartpark.exam.franciscoramos.dao.repository;

import com.smartpark.exam.franciscoramos.dao.entity.ParkingOccupancy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingOccupancyRepository extends JpaRepository<ParkingOccupancy, String> {
    boolean existsByPlateNoAndExitTimeIsNull(String plateNo);
    Optional<ParkingOccupancy> findByPlateNoAndExitTimeIsNull(String plateNo);
    List<ParkingOccupancy> findByLotIdAndExitTimeIsNull(String lotId);
}
