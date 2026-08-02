public class Patient extends Person{
    private String disease;
    private boolean admitted;

    public Patient(String id , String name , String family , String disease , boolean admitted){
        super(id, name,family);
        this.disease = disease;
        this.admitted = admitted;
    }

    public String getDisease(){
        return disease;
    }
    public boolean isAdmitted(){
        return admitted;
    }
    public void setDisease(String disease){
        this.disease=disease;
    }
    public void setAdmitted(boolean admit){
        this.admitted=admit;
    }

    @Override
    public String toString(){
        return super.toString() + "with: " + disease + " sickness , " + (admitted ? "admitted":"not admitted");
    }
}
