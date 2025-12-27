package com.examly.springapp.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long appointmentId;
    @ManyToOne
    @JoinColumn(name="patientId")
    private Patient patient;
    @ManyToOne
    @JoinColumn(name="doctorId")
    private Doctor doctor;
    @Column
    private Date appointmentTime;
    @Column
    private String status;
    private String notes;
    public Appointment(){

    }
    public Appointment(Patient patient,Doctor doctor,Date appointmentTime,String status,String notes){
        this.patient=patient;
        this.doctor=doctor;
        this.appointmentTime=appointmentTime;
        this.status=status;
        this.notes=notes;
    }
    public Long getAppointmentId(){
        return appointmentId;
    }
    public void setAppointmentId(Long appointmentId){
        this.appointmentId=appointmentId;
    }
    public Patient getPatient(){
        return patient;
    }
    public void setPatient(Patient patient){
           this.patient=patient;
    }
    public Doctor getDoctor(){
        return doctor;
    }
    public void setDoctor(Doctor doctor){
         this.doctor=doctor;
    }
    public Date getAppointmentTime(){
        return appointmentTime;
    }
    public void setAppointmentTime(Date appointmentTime){
        this.appointmentTime=appointmentTime;
    }
    public String getStatus(){
           return status;
    }
    public void setStatus(String status){
        this.status=status;
    }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
}
