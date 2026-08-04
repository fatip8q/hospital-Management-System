import java.io.*;

//ai
public class DataManager {
    private static final String DATA_FILE = "hospital_data.ser";

    public static void saveData(Hospital hospital) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(hospital);
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }

    public static Hospital loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            Hospital hospital = (Hospital) ois.readObject();
            System.out.println("Data loaded successfully.");
            return hospital;
        } catch (FileNotFoundException e) {
            System.out.println("No saved data found. Starting new session.");
            return Hospital.getInstance();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading data: " + e.getMessage());
            return Hospital.getInstance();
        }
    }
}