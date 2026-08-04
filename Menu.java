import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private Hospital hospital ; 
    private Scanner scanner;

    public Menu(){
        hospital = DataManager.loadData();
        scanner = new Scanner(System.in);
    }

    public void start(){
        while (true) {
            System.out.println("\n===== Hospital Management System =====");
            System.out.println("1. Register new patient");
            System.out.println("2. Admit patient to ward");
            System.out.println("3. Discharge patient");
            System.out.println("4. Schedule appointment");
            System.out.println("5. Complete appointment");
            System.out.println("6. Show status");
            System.out.println("7. Show patient list");
            System.out.println("8. Show doctor list");
            System.out.println("9. Save and exit");
            System.out.println("0. Exit without saving");
            System.out.print("Choose option: ");

            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 : 
                    registerPatient();
                    break;
                case 2 : 
                    admitPatient();
                    break;
                case 3 : 
                    dischargePatient();
                    break;
                case 4 :
                    scheduleAppointment();
                    break;
                case 5 :
                    completeAppointment();
                    break;
                case 6 :
                    hospital.showStatus();
                    break;
                case 7 : 
                    showPatients();
                    break;
                case 8 : 
                    showDoctors();
                    break;
                case 9 : {
                    DataManager.saveData(hospital);
                    System.out.println("Exiting...");
                    return;
                }
                case 0 : {
                    System.out.println("Exiting without saving.");
                    return;
                }
                default :
                     System.out.println("Invalid option.");
            }
        }
    }

    private void showDoctors() {
        List<Doctor> doctors = hospital.getDoctors();
        if (doctors.isEmpty()) {
            System.out.println("no doctors here");
        } else {
            for (Doctor doctor : doctors) {
                System.out.println("doctors list: ");
                System.out.println("Dr. " + doctor.getName() + " " +doctor.getFamily() + ": " + doctor.getAppointments().size() + "/" + doctor.getMaxAppPerDay());
            }
        }
    }

    private void showPatients() {
        List<Patient> patients = hospital.getPatients();
        if(patients.isEmpty()){
            System.out.println("there is no patient here");
        }
        System.out.println("patient list: ");
        for (Patient patient : patients) {
            
            System.out.println("Mr / Ms: " + patient.getName() + " "+patient.getFamily());
        }
    }

    private void completeAppointment() {
        System.out.print("Enter patient ID: ");
        String pid = scanner.nextLine();
        Patient p = hospital.findPatientById(pid);
        //98 is ai 
        List<Appointment> pending = p.getApp().stream().filter(a -> !a.isCompleted()).toList();
        System.out.println("Pending appointments:");
        for (int i = 0; i < pending.size(); i++) {
            System.out.println((i+1) + ". " + pending.get(i));
        }
        System.out.print("Select appointment number to complete: ");
        int idx = Integer.parseInt(scanner.nextLine()) - 1;
        Appointment app = pending.get(idx);
        hospital.completeAppointment(app);
    }

    private void scheduleAppointment() {
        System.out.println("enter patient id: ");
        String patientId = scanner.nextLine();
        Patient patinet = hospital.findPatientById(patientId);
        System.out.println("enter doctor id: ");
        String doctorId =scanner.nextLine();
        //ai
        System.out.print("Enter hour (0-23): ");
        int hour = Integer.parseInt(scanner.nextLine());
        if (hour < 0 || hour > 23) {
            System.out.println("Invalid hour.");
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime dt = LocalDateTime.of(now.getYear(), now.getMonth(), now.getDayOfMonth(), hour, 0);
        if (dt.isBefore(now)) {
            System.out.println("Appointment time must be in the future.");
            return;
        }
        if(hospital.scheduleAppointment(patinet, doctorId, dt)){
            System.out.println("appointment ok.");
        } else { 
            System.out.println("apointment not ok.");
        }
    }

    private void dischargePatient() {
        System.out.println("enter patient id: ");
        String id = scanner.nextLine();
        Patient patient = hospital.findPatientById(id);
        if (patient == null) {
            System.out.println("patient not found ");
        }
        hospital.dischargePatient(patient);
    }

    private void admitPatient() {
        System.out.println("enter patient id:");
        String id = scanner.nextLine();
        Patient patient = hospital.findPatientById(id);
        System.out.println("enter ward name: ");
        String wardName = scanner.nextLine();
        if (hospital.admitPatient(patient, wardName)) {
            System.out.println("admit success");
        } else { 
            System.out.println("admit failed");
        }
    }

    private void registerPatient() {
        System.out.println("enter patient Id: ");
        String id = scanner.nextLine();
        if(hospital.findPatientById(id) != null){
            System.out.println("patient already exist with this id!");
            return;
        }
        System.out.println("enter patient name: ");
        String name = scanner.nextLine();
        System.out.println("enter patient family: ");
        String family = scanner.nextLine();
        System.out.println("enter patient disease: ");
        String disease = scanner.nextLine();
        Patient patient = new Patient(id, name, family,disease);
        hospital.getPatients().add(patient);
        System.out.println("patient registered: " + patient);
    }
    
}
