package com.examly.springapp.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.repository.DoctorRepository;


@RestController
@RequestMapping("/doctors")
public class DoctorController {

  @Autowired
  private DoctorRepository doctorRepo;
  
 
  @PostMapping
  public ResponseEntity<Doctor> createDoctor (@RequestBody Doctor doctor){
    if(doctor==null){
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    Doctor d=doctorRepo.save(doctor);
    return new ResponseEntity<>(d,HttpStatus.CREATED);
  }
  @GetMapping
  public ResponseEntity<List<Doctor>> getAllDoctor(){
    List<Doctor> doctors=doctorRepo.findAll();
    if(doctors.isEmpty()){
      return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    return ResponseEntity.ok(doctors);
  }
  @PutMapping("/{doctorId}")
  public Doctor putDoctor(@PathVariable Long doctorId,
  @RequestBody Doctor updateDoctor){
    Doctor doctor=doctorRepo.findById(doctorId).orElseThrow();
    doctor.setName(updateDoctor.getName());
    doctor.setEmail(updateDoctor.getEmail());
    doctor.setSpecialization(updateDoctor.getSpecialization());
    doctor.setPhone(updateDoctor.getPhone());
    doctor.setRoomNumber(updateDoctor.getRoomNumber());
    return doctorRepo.save(doctor);
    }
  @DeleteMapping("/{doctorId}")
  public String deleteUser(@PathVariable Long doctorId){
    doctorRepo.deleteById(doctorId);
    return "Deleted Successfully";
  }
  @GetMapping("/{doctorId}")
  public Doctor getUserById(@PathVariable Long doctorId){
    return doctorRepo.findById(doctorId).orElseThrow();
  }
  @GetMapping("/page/{page}/{size}")
  public Page<Doctor> getDoctorWithPagination(@PathVariable int page,@PathVariable int size){
         Pageable pageable=PageRequest.of(page,size);
         Page<Doctor>doctor=doctorRepo.findAll(pageable);
         return doctor;
  }
  
}
