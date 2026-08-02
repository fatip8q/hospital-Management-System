import java.util.ArrayList;
import java.util.List;

public class Ward {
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

    @Override
    public String toString(){
        return "we can admit " + getAdmits() + "/" + getCapacity() ; 
    }
}
