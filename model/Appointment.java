package model;
import java.io.Serializable;
import java.time.LocalDateTime;

public class Appointment implements Serializable{
    private static final long serialVersionUID = 1L;
    private Patient patient ; 
    private Doctor doctor ; 
    private LocalDateTime time ; 
    private double cost ; 
    private boolean completed ; 


    public Appointment(Patient patient , Doctor doctor , LocalDateTime time , double cost){
        this.patient = patient;
        this.doctor=doctor;
        this.time = time ; 
        this.cost = cost ; 
        this.completed = false ; 


    }
    
    public Patient getPatient(){
        return patient; 
    }
    public Doctor getDoctor(){
        return doctor;
    }
    public LocalDateTime getTime(){
        return time;
    }
    public double getCost(){
        return cost;
    }
    public boolean isCompleted(){
        return completed;
    }
    public void setCompleted(boolean completed){
        this.completed=completed;
    }

    @Override
    public String toString(){
        return "appointment for: " + patient.getName() + " with Dr: " + doctor.getName() + " " + doctor.getFamily() + " at " + time + " costs" + cost + " T , is:" + completed;
    }
}

