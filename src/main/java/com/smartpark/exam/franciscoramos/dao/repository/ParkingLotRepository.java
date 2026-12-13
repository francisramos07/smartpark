package com.smartpark.exam.franciscoramos.dao.repository;

import com.smartpark.exam.franciscoramos.dao.entity.ParkingLot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParkingLotRepository extends JpaRepository<ParkingLot, String> {

    @Query("SELECT p FROM ParkingLot p where p.id =:id")
    Optional<ParkingLot> findLotById(@Param("id") String id);
}
