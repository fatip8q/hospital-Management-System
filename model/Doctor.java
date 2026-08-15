package model;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Doctor extends Person implements Serializable{
    private static final long serialVersionUID = 1L;
    private String proffesion;
    private String workingTimes;
    private int maxAppPerDay;
    private List<Appointment> apps;
    private Ward ward ; 
    
    public Doctor(String id , String name , String family , String proffesion , String workingTimes , int maxAppPerDay){
        super(id,name,family);
        this.proffesion=proffesion;
        this.workingTimes=workingTimes;
        this.maxAppPerDay = maxAppPerDay ; 
        this.apps = new ArrayList<>();
        this.ward = null ; 
    }

    public String getProffesion(){
        return proffesion;
    }
    public String getWorkingtimes(){
        return workingTimes;
    }
    public int getMaxAppPerDay(){
        return maxAppPerDay;
    }
    public List<Appointment> getAppointments(){
        return apps;
    }
    public Ward getWard(){
        return ward;
    }
    public void setProffesion(String proffesion){
        this.proffesion=proffesion;
    }
    public void setWorkingTimes(String workingTimes){
        this.workingTimes=workingTimes;
    }
    public void setMaxAppPerDay(int maxAppPerDay){
        this.maxAppPerDay = maxAppPerDay;
    }
    public void setWard(Ward ward){
        this.ward = ward;
    }

    public boolean haveTime(){
        return apps.size() < maxAppPerDay ; 
    }

    public void addApps(Appointment app){
        apps.add(app);
    }
    public void removeApps(Appointment app){
        apps.remove(app);
    }


    @Override
    public String toString(){
        return super.toString() + " with proffesion: " + proffesion + " ,working times are: " + workingTimes + " on: " + ( ward != null ? ward.getName():"None") ; 
    }
}
