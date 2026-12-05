package com.example.VehicleDrivingSchoolManagementSystem.DAO;

import java.util.List;
import org.springframework.stereotype.Component;

import com.example.VehicleDrivingSchoolManagementSystem.Model.VehicleEntity;
import com.example.VehicleDrivingSchoolManagementSystem.Repository.VehicleRepository;

@Component
public class VehicleDAO {
    private final VehicleRepository vehicleRepository;

    public VehicleDAO(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public VehicleEntity saveVehicle(VehicleEntity vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public List<VehicleEntity> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public VehicleEntity getVehicleById(Integer id) {
        return vehicleRepository.findById(id).orElse(null);
    }

    public VehicleEntity updateVehicle(Integer id, VehicleEntity vehicle) {
        VehicleEntity existingVehicle = vehicleRepository.findById(id).orElse(null);

        if (existingVehicle != null) {
            existingVehicle.setCourseName(vehicle.getCourseName());
            existingVehicle.setVehicleCategory(vehicle.getVehicleCategory());
            existingVehicle.setInstructorName(vehicle.getInstructorName());
            existingVehicle.setDurationDays(vehicle.getDurationDays());
            existingVehicle.setCourseFee(vehicle.getCourseFee());
            existingVehicle.setNumberOfSessions(vehicle.getNumberOfSessions());
            existingVehicle.setCourseStatus(vehicle.getCourseStatus());
            return vehicleRepository.save(existingVehicle);
        }

        return null;
    }

    public void deleteVehicle(Integer id) {
        vehicleRepository.deleteById(id);
    }

    public List<VehicleEntity> findByCourseName(String courseName) {
        return vehicleRepository.findByCourseName(courseName);
    }

    public List<VehicleEntity> findByInstructorName(String instructorName) {
        return vehicleRepository.findByInstructorName(instructorName);
    }

    public List<VehicleEntity> findByVehicleCategory(String vehicleCategory) {
        return vehicleRepository.findByVehicleCategory(vehicleCategory);
    }

    public List<VehicleEntity> findByCourseStatus(String courseStatus) {
        return vehicleRepository.findByCourseStatus(courseStatus);
    }
}
