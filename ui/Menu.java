package ui;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import model.Appointment;
import model.Colors;
import model.Doctor;
import model.Hospital;
import model.Patient;
import model.Ward;
import service.DataManager;

public class Menu {
    private Hospital hospital ; 
    private Scanner scanner;
    

    public Menu(){
        hospital = DataManager.loadData();
        scanner = new Scanner(System.in);
    }

    public void start(){
        while (true) {
            showMenuHeader();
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
            System.out.println("10. hospital admin page");
            System.out.println("0. Exit without saving");
            System.out.println("Choose option: ");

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
                case 10: 
                    adminPage();
                    break;
                case 0 : {
                    System.out.println("Exiting without saving.");
                    return;
                }
                default :
                     System.out.println(Colors.RED + "Invalid option." + Colors.RESET);
            }
        }
    }

    private void adminPage() {
        while (true) {
            System.out.println("=====add new=====");
            System.out.println("1. Add new ward");
            System.out.println("2. Add new doctor");
            System.out.println("3.back to main menu");
            System.out.println("choose option: ");

            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    addWard();
                    break;
                case 2:
                    addDoctor();
                    break;
                case 3:
                    System.out.println(Colors.RED + "returning to main menu ...." + Colors.RESET);
                    return;
                default:
                    System.out.println(Colors.RED + "invalid option " + Colors.RESET);
            }
        }
    }

    private void addDoctor() {
        //String id , String name , String family , String proffesion , String workingTimes , int maxAppPerDay
        System.out.println("enter an Id: ");
        String id = scanner.nextLine();
        System.out.println("enter doctor's name: ");
        String name = scanner.nextLine();
        System.out.println("enter doctor's proffesion: ");
        String prof = scanner.nextLine();
        System.out.println("enter doctor's workingtimes (like 18:00-23:00");
        String workingTimes = scanner.nextLine();
        System.out.println("enter doctor's max Appointments");
        int ma = Integer.parseInt(scanner.nextLine());

        Doctor d = new Doctor(id, name, name, prof, workingTimes, ma);

        System.out.println("available wards : ");
        List<Ward> wards = hospital.getWards();
        for (int i = 0; i < wards.size(); i++) {
            System.out.println(Colors.BLUE + (i + 1) + wards.get(i).getName() + Colors.RESET);
        }
        System.out.println("select ward for doctor: ");
        int wIndex = Integer.parseInt(scanner.nextLine());
        Ward selectedW = wards.get(wIndex);
        selectedW.addDoctor(d);
        hospital.getDoctors().add(d);
        System.out.println(Colors.GREEN+"Dr. " +d.getName() + " " + d.getFamily() +  "added succesfully to " +selectedW.getName()+ Colors.RESET);

    }

    private void addWard() {
        // String name , int capacity 
        System.out.println("enter new ward name: ");

        
        String newWard = scanner.nextLine();
        System.out.println("enter ward's capacity");
        int capacity = Integer.parseInt(scanner.nextLine());

        Ward ward = new Ward(newWard, capacity);
        hospital.getWards().add(ward);
        System.out.println(Colors.GREEN + "ward added succesfully" + Colors.RESET);


    }

    private void showDoctors() {
        List<Doctor> doctors = hospital.getDoctors();
        if (doctors.isEmpty()) {
            System.out.println(Colors.RED+"no doctors here"+Colors.RESET);
        } else {
            for (Doctor doctor : doctors) {
                System.out.println("doctors list: ");
                System.out.println(Colors.BLUE + "Dr. " + doctor.getName() + " " +doctor.getFamily() + ": " + doctor.getAppointments().size() + "/" + doctor.getMaxAppPerDay()+Colors.RESET);
            }
        }
    }

    private void showPatients() {
        List<Patient> patients = hospital.getPatients();
        if(patients.isEmpty()){
            System.out.println(Colors.RED + "there is no patient here" + Colors.RESET);
        }
        System.out.println("patient list: ");
        for (Patient patient : patients) {
            
            System.out.println(Colors.GREEN+"Mr / Ms: " + patient.getName() + " "+patient.getFamily() +Colors.RESET);
        }
    }

    private void completeAppointment() {
        List<Patient> patients = hospital.getPatients();
        System.out.println("patient list: ");
        for (Patient patient : patients) {
            
            System.out.println(Colors.BLUE+ "-- Mr / Ms: " + patient.getName() + " "+patient.getFamily() + patient.getId() +Colors.RESET);
        }
        System.out.print("Enter patient ID: ");
        String pid = scanner.nextLine();
        Patient p = hospital.findPatientById(pid);
        if (p ==null) {
            System.out.println(Colors.RED + "patient not found" + Colors.RESET);
            return;
        }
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
        List<Patient> patients = hospital.getPatients();
        System.out.println("patient list: ");
        for (Patient patient : patients) {
            
            System.out.println(Colors.BLUE + "-- Mr / Ms: " + patient.getName() + " "+patient.getFamily()+ " " + patient.getId() + Colors.RESET);
        }
        System.out.println("enter patient id: ");
        String patientId = scanner.nextLine();
        Patient patinet = hospital.findPatientById(patientId);
        List<Doctor> doctors = hospital.getDoctors();
        System.out.println("doctor list: ");
        for (Doctor doctor: doctors) {
            
            System.out.println(Colors.BLUE + "-- Dr. : " + doctor.getName() + " "+doctor.getFamily() + Colors.GREEN + " id: " + Colors.RESET + Colors.BLUE+ doctor.getId() +Colors.RESET  + Colors.GREEN+" ward: " + Colors.RESET +Colors.BLUE + doctor.getWard() +Colors.RESET+ Colors.GREEN+ 
                " times: " +Colors.RESET +Colors.BLUE+ doctor.getWorkingtimes()+ Colors.RESET);
        }
        System.out.println("enter doctor id: ");
        String doctorId =scanner.nextLine();
        Doctor doc = hospital.findDoctorById(doctorId);
        if (doc == null) {
            System.out.println(Colors.RED + "doctor not found" + Colors.RESET);
            return;
        }
        //ai
        System.out.print("Enter hour (0-23): ");
        int hour = Integer.parseInt(scanner.nextLine());
        if (hour < 0 || hour > 23) {
            System.out.println(Colors.RED + "Invalid hour." + Colors.RED);
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime dt = LocalDateTime.of(now.getYear(), now.getMonth(), now.getDayOfMonth(), hour, 0);
        if (dt.isBefore(now)) {
            System.out.println(Colors.RED + "Appointment time must be in the future." + Colors.RESET);
            return;
        }
        if(hospital.scheduleAppointment(patinet, doctorId, dt)){
            System.out.println(Colors.GREEN +"appointment ok." + Colors.RESET);
        } else { 
            System.out.println(Colors.RED + "apointment not ok." + Colors.RESET);
        }
    }

    private void dischargePatient() {
        List<Patient> patients = hospital.getPatients();
        System.out.println("patient list: ");
        for (Patient patient : patients) {
            
            System.out.println(Colors.BLUE+"-- Mr / Ms: " + patient.getName() + " "+patient.getFamily() + " " + patient.getId() +Colors.RESET);
        }
        System.out.println("enter patient id: ");
        String id = scanner.nextLine();
        Patient patient = hospital.findPatientById(id);
        if (patient == null) {
            System.out.println(Colors.RED + "patient not found " + Colors.RESET);
        }
        hospital.dischargePatient(patient);
    }

    private void admitPatient() {
        List<Patient> patients = hospital.getPatients();
        System.out.println("patient list: ");
        for (Patient patient : patients) {
            
            System.out.println(Colors.BLUE + "-- Mr / Ms: " + patient.getName() + " "+patient.getFamily()  + Colors.GREEN+ " id: "+Colors.RESET + patient.getId() +Colors.RESET);
        }

        System.out.println("enter patient id:");
        String id = scanner.nextLine();
        Patient patient = hospital.findPatientById(id);
        if (patient == null) {
            System.out.println(Colors.RED + "patient not found" +Colors.RESET);
            return;
        }
        System.out.println("enter ward name: ");
        System.out.println(Colors.BLUE + "Emergency/Internal/Surgery" + Colors.RESET);
        String wardName = scanner.nextLine();
        if (hospital.admitPatient(patient, wardName)) {
            System.out.println(Colors.GREEN + "admit success" + Colors.RESET);
        } else { 
            System.out.println(Colors.RED+"admit failed"+Colors.RESET);
        }
    }

    private void registerPatient() {
        System.out.println("enter patient Id: ");
        String id = scanner.nextLine();
        if(hospital.findPatientById(id) != null){
            System.out.println(Colors.RED+"patient already exist with this id!"+Colors.RESET);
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
        System.out.println(Colors.GREEN + "patient registered: " + patient + Colors.RESET);
    }

    //ai
    private void showMenuHeader() {
    LocalDateTime now = LocalDateTime.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
    String formattedDateTime = now.format(formatter);
    
    System.out.println("═══════════════════════════════════════════");
    System.out.println("     🏥 سیستم مدیریت بیمارستان");
    System.out.println("     📅 " + formattedDateTime);
    System.out.println("═══════════════════════════════════════════");
}
    
}
