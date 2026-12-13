package com.smartpark.exam.franciscoramos.dao.repository;

import com.smartpark.exam.franciscoramos.dao.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, String> {
}
