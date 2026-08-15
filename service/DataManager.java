package service;
import java.io.*;

import model.Colors;
import model.Hospital;

//ai
public class DataManager {
    private static final String DATA_FILE = "hospital_data.ser";

    public static void saveData(Hospital hospital) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(hospital);
            System.out.println(Colors.GREEN + "Data saved successfully." + Colors.RESET);
        } catch (IOException e) {
            System.err.println(Colors.RED + "Error saving data: " + e.getMessage() + Colors.RED);
        }
    }

    public static Hospital loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            Hospital hospital = (Hospital) ois.readObject();
            System.out.println(Colors.GREEN + "Data loaded successfully." + Colors.RESET);
            return hospital;
        } catch (FileNotFoundException e) {
            System.out.println(Colors.RED + "No saved data found. Starting new session." + Colors.RESET);
            return Hospital.getInstance();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println(Colors.RED + "Error loading data: " + e.getMessage() + Colors.RED);
            return Hospital.getInstance();
        }
    }
}