package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.PatientRepository;

@RestController
@RequestMapping("/patients")
public class PatientController {
    @Autowired
    private PatientRepository repo;
    @GetMapping("/{id}")
    public Patient getById(@PathVariable Long id){
        return repo.findById(id).orElseThrow();
    }
    @PostMapping
    public ResponseEntity<Patient> addPatient(@RequestBody Patient patient){
        try{
        Patient p=repo.save(patient);
        return new ResponseEntity<>(p,HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable Long id,@RequestBody Patient patient){
        Patient p=repo.findById(id).orElseThrow();
        p.setName(patient.getName());
        p.setEmail(patient.getEmail());
        p.setPhone(patient.getPhone());
        p.setAddress(patient.getAddress());
        p.setAge(patient.getAge());
        return repo.save(p);
    }

}
