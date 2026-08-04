import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Hospital {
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

        if(!patients.contains(patient)){
            patients.add(patient);
        }
        if (ward.admitPatient(patient)) {
            billingsystem.chargePatient(patient, ward);
            System.out.println("Patient " + patient.getName() + patient.getFamily() + " admitted to " + wardName);
            
            return true;
        }
        return false;
    }

    public boolean dischargePatient(Patient patient){
        Ward ward =patient.getWard();
        if (ward.dischargePatient(patient)) {
            System.out.println("patient: " + patient.getName() + patient.getFamily() + "discharged");
            if(ward.isEmpty()){
                ward.getExtraMoney();
                System.out.println("ward: " + ward.getName() +" is now empty ,perfect");
            }
            return true;
        }
        return false;
    }

    //Ai
    public boolean scheduleAppointment(Patient patient, String doctorId, LocalDateTime dateTime) {
        Doctor doctor = findDoctorById(doctorId);
        
        int hour = dateTime.getHour();
        String[] hours = doctor.getWorkingtimes().split("-");
        int start = Integer.parseInt(hours[0].split(":")[0]);
        int end = Integer.parseInt(hours[1].split(":")[0]);
        if (hour < start || hour >= end) {
            System.out.println("Appointment time outside doctor's working hours.");
            return false;
        }
        if (!doctor.haveTime()) {
            System.out.println("Doctor's appointment capacity full for today.");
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
        System.out.println("Appointment completed.");
    }

    public void showStatus(){
        System.out.println("--hospital status--");
        System.out.println("total patients: " + patients.size());
        for (Ward ward : wards) {
            System.out.println(ward);
            //ai
            System.out.println("  Doctors: " + ward.getDoctors().stream().map(Doctor::getName).collect(Collectors.joining(", ")));
            System.out.println("  Patients: " + ward.getPatients().stream().map(Patient::getName).collect(Collectors.joining(", ")));


        }
        billingsystem.showIncome();
    }

    public static void resetInstance() {
        instance = null;
    }

    
}
