package model;
import java.io.Serializable;

public class BillingSystem implements Serializable{
    private static final long serialVersionUID = 1L;
    private double totalIncome;
    private static final double BASE_COST = 100_00.0; 
    private static final double BONUS_MONEY = 500_00.0; 

    public BillingSystem(){
        this.totalIncome = 0 ; 
    }

    public double getTotalIncome(){
        return totalIncome;
    }

    public double calculateBill(Patient patient , Ward ward){
        double amount = ward.getExtraMoney();
        double total = BASE_COST * (1 + amount);
        return total;
    }

    public void chargePatient(Patient patient , Ward ward){
        double money = calculateBill(patient, ward);
        totalIncome += money;
        System.out.println(patient.getName() + " " + patient.getFamily() + " charged and paid " + money + " T");
    }

    public void addIncome(double amount){
        totalIncome += amount;
    }

    public void addBonus() {
        totalIncome += BONUS_MONEY;
        System.out.println(BONUS_MONEY + " T added for complete ward discharge.");
    }

    public void showIncome() {
        System.out.println("Total Hospital Income: " + totalIncome + " T.");
    }
    
}
