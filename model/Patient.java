package model;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Patient extends Person implements Serializable{
    private static final long serialVersionUID = 1L;
    private List<Appointment> apps;
    private String disease;
    private boolean admitted;
    private Ward ward ; 

    public Patient(String id , String name , String family , String disease ){
        super(id, name,family);
        this.disease = disease;
        this.admitted =false ; 
        this.apps = new ArrayList<>();
        this.ward = null ;
    }

    public String getDisease(){
        return disease;
    }
    public boolean isAdmitted(){
        return admitted;
    }
    public List<Appointment> getApp(){
        return apps;
    }
    public Ward getWard(){
        return ward;
    }
    public void setDisease(String disease){
        this.disease=disease;
    }
    public void setAdmitted(boolean admit){
        this.admitted=admit;
    }
    public void setWard(Ward ward){
        this.ward = ward ; 
    }

    public void addAppointment(Appointment app){
        apps.add(app);
    }

    @Override
    public String toString(){
        return super.toString() + " with: " + disease + " sickness , " + (admitted ? "admitted":"not admitted");
    }
}
