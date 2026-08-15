package model;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Ward implements Serializable{
    private static final long serialVersionUID = 1L;
    private String name; 
    private int capacity;
    private List<Patient> patients;
    private List<Doctor> doctors;

    public Ward(String name , int capacity ){
        this.name = name;
        this.capacity = capacity;
        this.patients = new ArrayList<>();
        this.doctors = new ArrayList<>();
    }

    public String getName(){
        return name;
    }
    public int getCapacity(){
        return capacity;
    }
    public List<Patient> getPatients(){
        return patients;
    }
    public List<Doctor> getDoctors(){
        return doctors;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setCapacity(int capacity){
        this.capacity = capacity;
    }
    public boolean isFull(){
        return patients.size() >= capacity; 
    }
    public boolean isEmpty(){
        return patients.isEmpty();
    }

    public int getAdmits(){
        return patients.size();
    }

    public boolean admitPatient(Patient patient){
        if(isFull()){
            return false;
        }

        patients.add(patient);
        patient.setAdmitted(true);
        patient.setWard(this);
        return true;
    }

    public boolean dischargePatient(Patient patient){
        if (patients.remove(patient)) {
            patient.setAdmitted(false);
            patient.setWard(null);
            return true;
        }
        return false ; 
    }

    public void addDoctor(Doctor doctor){   
        doctors.add(doctor);
        doctor.setWard(this);
    }

    public double getExtraMoney() {
        switch (name.toLowerCase()) {
            case "emergency": return 0.5;
            case "surgery": return 0.3;
            default: return 0.1;
        }
    }


    @Override
    public String toString(){
        return "we can admit " + getAdmits() + "/" + getCapacity() ; 
    }
}
