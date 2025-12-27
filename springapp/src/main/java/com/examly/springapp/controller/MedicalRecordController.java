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

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.repository.MedicalRecordRepository;
import com.examly.springapp.service.MedicalRecordService;

@RestController
@RequestMapping("/medicalrecords")
public class MedicalRecordController {
    @Autowired
    private MedicalRecordRepository repo;

    @PostMapping
    public ResponseEntity<MedicalRecord> addMedicalRecord(@RequestBody MedicalRecord medicalRecord){
        return new ResponseEntity<>(repo.save(medicalRecord),HttpStatus.CREATED);
    }

    @Autowired
    private MedicalRecordService service;
    @GetMapping("/patient/{id}")
    public ResponseEntity<?> getByPatientId(@PathVariable Long id){
        List<MedicalRecord> m=service.getByPatientId(id);
        if(m.isEmpty()){
            return new ResponseEntity<>("No medical records found",HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(m,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicalRecord>getById(@PathVariable Long id){
        MedicalRecord m=repo.findById(id).orElse(null);
        if(m==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(m,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicalRecord> updateById(@PathVariable Long id,@RequestBody MedicalRecord medicalRecord){
        MedicalRecord m=repo.findById(id).orElse(null);
        if(m==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        m.setDiagnosis(medicalRecord.getDiagnosis());
        m.setPrescription(medicalRecord.getPrescription());
        m.setPatient(medicalRecord.getPatient());
        MedicalRecord finall=repo.save(m);
        return new ResponseEntity<>(finall,HttpStatus.OK);

    }

}
