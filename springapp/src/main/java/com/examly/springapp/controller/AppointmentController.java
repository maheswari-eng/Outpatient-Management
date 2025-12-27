package com.examly.springapp.controller;

import java.util.List;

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

import com.examly.springapp.model.Appointment;
import com.examly.springapp.repository.AppointmentRepository;
import com.examly.springapp.service.AppointmentService;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    @Autowired
    private AppointmentRepository repo;

    @PostMapping
    public ResponseEntity<Appointment> addAppointment(@RequestBody Appointment appointment){
          return new ResponseEntity<>(repo.save(appointment),HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getById(@PathVariable Long id){
        Appointment a=repo.findById(id).orElse(null);
        if(a==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(a,HttpStatus.OK);
    }

    @Autowired
    private AppointmentService service;
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Appointment>> getByStatus(@PathVariable String status){
        List<Appointment>a=service.getByStatus(status);
        if(a.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(a,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(@PathVariable Long id,@RequestBody Appointment appointment){
        Appointment a=repo.findById(id).orElse(null);
        if(a==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        a.setDoctor(appointment.getDoctor());
        a.setPatient(appointment.getPatient());
        a.setAppointmentTime(appointment.getAppointmentTime());
        a.setStatus(appointment.getStatus());
        a.setNotes(appointment.getNotes());
        return new ResponseEntity<>(repo.save(a),HttpStatus.OK);
    }
}
