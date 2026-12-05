package com.example.VehicleDrivingSchoolManagementSystem.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.VehicleDrivingSchoolManagementSystem.Model.VehicleEntity;

@Repository
public interface VehicleRepository extends JpaRepository<VehicleEntity, Integer> {
    List<VehicleEntity> findByCourseName(String courseName);
    List<VehicleEntity> findByInstructorName(String instructorName);
    List<VehicleEntity> findByVehicleCategory(String vehicleCategory);
    List<VehicleEntity> findByCourseStatus(String courseStatus);
}