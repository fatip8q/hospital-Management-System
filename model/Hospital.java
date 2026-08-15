package model;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Hospital implements Serializable{
    private static final long serialVersionUID = 1L;
    //Ai
    private static Hospital instance;

    private List<Ward> wards  ;
    private List<Doctor> doctors ; 
    private BillingSystem billingsystem ; 
    private List<Patient> patients ; 
    private boolean emergencyMode;

    private Hospital(){
        wards = new ArrayList<>();
        doctors = new ArrayList<>();
        patients = new ArrayList<>();
        billingsystem = new BillingSystem();
        emergencyMode =false;
        data();
    }

    public static Hospital getInstance(){
        if (instance == null) {
            instance = new Hospital();
        }
        return instance;
    }

    public List<Ward> getWards(){
        return wards;
    }
    public List<Patient> getPatients(){

        return patients;
    }
    public List<Doctor> getDoctors(){
        return doctors;
    }
    public BillingSystem getBillingSystem(){
        return billingsystem;
    }
    public boolean isEmergencyMode(){
        return emergencyMode;
    }
    public void setEmergencyMode(boolean emergencymode){
        this.emergencyMode=emergencymode;
    }

    public void data(){
        Ward emergency = new Ward("Emergency", 3);
        Ward internal = new Ward("Internal", 5);
        Ward surgery = new Ward("Surgery", 4);

        wards.add(emergency);
        wards.add(internal);
        wards.add(surgery);

        Doctor d1 = new Doctor("D1", "Dr. Fatemeh", "kakaei","Cardiology", "08:00-16:00", 5);
        Doctor d2 = new Doctor("D2", "Dr. Zahra", "kakaei","Neurology", "09:00-17:00", 4);
        Doctor d3 = new Doctor("D3", "Dr. Amirhossein","kakaei", "Surgery", "08:00-14:00", 3);

        emergency.addDoctor(d1);
        internal.addDoctor(d2);
        surgery.addDoctor(d3);

        doctors.add(d1);
        doctors.add(d2);
        doctors.add(d3);
    }

    //ai
    public Ward findWardByName(String name) {
        return wards.stream().filter(w -> w.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
    //ai
    public Doctor findDoctorById(String id) {
        return doctors.stream().filter(d -> d.getId().equals(id)).findFirst().orElse(null);
    }
    //ai
    public Patient findPatientById(String id) {
        return patients.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }

    public boolean admitPatient(Patient patient , String wardName){
        Ward ward = findWardByName(wardName);
        if (ward == null) {
            System.out.println(Colors.RED + "ward not found" + Colors.RESET);
            return false;
        }
        if(ward.isFull()){
            System.out.println(Colors.RED + "ward is full" + Colors.RESET);
            return false;
        }
        if (patients.contains(patient)) {
            System.out.println(Colors.RED + "patient already registered" + Colors.RESET);
            return false;
        }
        if(!patients.contains(patient)){
            patients.add(patient);
        }
        if (ward.admitPatient(patient)) {
            billingsystem.chargePatient(patient, ward);
            System.out.println(Colors.GREEN + "Patient " + patient.getName() + patient.getFamily() + " admitted to " + wardName + Colors.RESET);
            
            return true;
        }
        return false;
    }

    public boolean dischargePatient(Patient patient){
        Ward ward =patient.getWard();
        if (ward == null) {
            System.out.println(Colors.RED + "patient not admiited" + Colors.RESET);
            return false;
        }
        if (ward.dischargePatient(patient)) {
            System.out.println("patient: " + patient.getName() + patient.getFamily() + "discharged");
            if(ward.isEmpty()){
                ward.getExtraMoney();
                System.out.println(Colors.GREEN +"ward: " + ward.getName() +" is now empty ,perfect" + Colors.RESET);
            }
            return true;
        }
        return false;
    }

    //Ai
    public boolean scheduleAppointment(Patient patient, String doctorId, LocalDateTime dateTime) {
        Doctor doctor = findDoctorById(doctorId);
        if (doctor == null) {
            System.out.println(Colors.RED + "doctor not found" + Colors.RESET);
            return false;
        }
        if (doctor.getWard() == null) {
            System.out.println(Colors.RED+"no ward for this doctor"+Colors.RESET);
            return false;
        }
        int hour = dateTime.getHour();
        String[] hours = doctor.getWorkingtimes().split("-");
        int start = Integer.parseInt(hours[0].split(":")[0]);
        int end = Integer.parseInt(hours[1].split(":")[0]);
        if (hour < start || hour >= end) {
            System.out.println(Colors.RED+"Appointment time outside doctor's working hours."+Colors.RESET);
            return false;
        }
        if (!doctor.haveTime()) {
            System.out.println(Colors.RED+"Doctor's appointment capacity full for today."+Colors.RESET);
            return false;
        }
        
        Appointment app = new Appointment(patient, doctor, dateTime, billingsystem.calculateBill(patient, doctor.getWard()));
        doctor.addApps(app);
        patient.addAppointment(app);
        billingsystem.addIncome(app.getCost());
        System.out.println("Appointment scheduled. Cost: " + app.getCost() + " T.");
        return true;
    }

    public void completeAppointment(Appointment app){
        if (app == null || app.isCompleted()) {
            return;
        }
        app.setCompleted(true);
        app.getDoctor().removeApps(app);
        System.out.println(Colors.GREEN + "Appointment completed." + Colors.RESET);
    }

    public void showStatus(){
        System.out.println(Colors.BLUE + "--hospital status--" + Colors.RESET);
        System.out.println("total patients: " + patients.size());
        for (Ward ward : wards) {
            System.out.println(ward);
            //ai
            System.out.println(Colors.BLUE + "  Doctors: " + ward.getDoctors().stream().map(Doctor::getName).collect(Collectors.joining(", ")) + Colors.RESET);
            System.out.println(Colors.BLUE + "  Patients: " + ward.getPatients().stream().map(Patient::getName).collect(Collectors.joining(", "))+ Colors.RESET);


        }
        billingsystem.showIncome();
    }

    public static void resetInstance() {
        instance = null;
    }

    
}
