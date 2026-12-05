package com.example.VehicleDrivingSchoolManagementSystem.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.VehicleDrivingSchoolManagementSystem.Model.VehicleEntity;
import com.example.VehicleDrivingSchoolManagementSystem.Service.VehicleService;
@CrossOrigin(origins = "*")
@RestController
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }
  
    @GetMapping("/vehicles")
    public List<VehicleEntity> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    @GetMapping("/vehicles/{id}")
    public VehicleEntity getVehicleById(@PathVariable Integer id) {
        return vehicleService.getVehicleById(id);
    }

    @PostMapping("/vehicles")
    public VehicleEntity createVehicle(@RequestBody VehicleEntity vehicle) {
        return vehicleService.createVehicle(vehicle);
    }

    @PutMapping("/vehicles/{id}")
    public VehicleEntity updateVehicle(@PathVariable Integer id, @RequestBody VehicleEntity vehicle) {
        return vehicleService.updateVehicle(id, vehicle);
    }

    @DeleteMapping("/vehicles/{id}")
    public String deleteVehicle(@PathVariable Integer id) {
        vehicleService.deleteVehicle(id);
        return "Vehicle deleted successfully";
    }

    @GetMapping("/vehicles/search/course")
    public List<VehicleEntity> searchByCourseName(@RequestParam String courseName) {
        return vehicleService.findByCourseName(courseName);
    }

    @GetMapping("/vehicles/search/instructor")
    public List<VehicleEntity> searchByInstructorName(@RequestParam String instructorName) {
        return vehicleService.findByInstructorName(instructorName);
    }

    @GetMapping("/vehicles/search/category")
    public List<VehicleEntity> searchByVehicleCategory(@RequestParam String vehicleCategory) {
        return vehicleService.findByVehicleCategory(vehicleCategory);
    }

    @GetMapping("/vehicles/search/status")
    public List<VehicleEntity> searchByCourseStatus(@RequestParam String courseStatus) {
        return vehicleService.findByCourseStatus(courseStatus);
    }
}