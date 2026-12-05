package com.example.VehicleDrivingSchoolManagementSystem.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.VehicleDrivingSchoolManagementSystem.DAO.VehicleDAO;
import com.example.VehicleDrivingSchoolManagementSystem.Model.VehicleEntity;

@Service
public class VehicleService {
    private final VehicleDAO vehicleDAO;

    public VehicleService(VehicleDAO vehicleDAO) {
        this.vehicleDAO = vehicleDAO;
    }

    public List<VehicleEntity> getAllVehicles() {
        return vehicleDAO.getAllVehicles();
    }

    public VehicleEntity getVehicleById(Integer id) {
        VehicleEntity vehicle = vehicleDAO.getVehicleById(id);
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle not found: " + id);
        }
        return vehicle;
    }

    public VehicleEntity createVehicle(VehicleEntity vehicle) {
        vehicle.setId(null);
        return vehicleDAO.saveVehicle(vehicle);
    }

    public VehicleEntity updateVehicle(Integer id, VehicleEntity vehicle) {
        VehicleEntity updatedVehicle = vehicleDAO.updateVehicle(id, vehicle);
        if (updatedVehicle == null) {
            throw new IllegalArgumentException("Vehicle not found: " + id);
        }
        return updatedVehicle;
    }

    public void deleteVehicle(Integer id) {
        if (vehicleDAO.getVehicleById(id) == null) {
            throw new IllegalArgumentException("Vehicle not found: " + id);
        }
        vehicleDAO.deleteVehicle(id);
    }

    public List<VehicleEntity> findByCourseName(String courseName) {
        return vehicleDAO.findByCourseName(courseName);
    }

    public List<VehicleEntity> findByInstructorName(String instructorName) {
        return vehicleDAO.findByInstructorName(instructorName);
    }

    public List<VehicleEntity> findByVehicleCategory(String vehicleCategory) {
        return vehicleDAO.findByVehicleCategory(vehicleCategory);
    }

    public List<VehicleEntity> findByCourseStatus(String courseStatus) {
        return vehicleDAO.findByCourseStatus(courseStatus);
    }
}
