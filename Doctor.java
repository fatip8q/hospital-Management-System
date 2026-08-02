public class Doctor extends Person {
    private String proffesion;
    private String workingTimes;
    
    public Doctor(String id , String name , String family , String proffesion , String workingTimes){
        super(id,name,family);
        this.proffesion=proffesion;
        this.workingTimes=workingTimes;
    }

    public String getProffesion(){
        return proffesion;
    }
    public String workingtimes(){
        return workingTimes;
    }
    public void setProffesion(String proffesion){
        this.proffesion=proffesion;
    }
    public void setWorkingTimes(String workingTimes){
        this.workingTimes=workingTimes;
    }

    @Override
    public String toString(){
        return super.toString() + " with proffesion: " + proffesion + " ,working times on ward: " + workingTimes ; 
    }
}
