import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;

public class Groupproject {

    public static void main(String[] args) {

        int choice;
        String answer;

        do {

            choice = Integer.parseInt(JOptionPane.showInputDialog(
                    "ELECTROGAZ BILLING SYSTEM\n"
                    + "1. Water Billing\n"
                    + "2. Electricity Billing\n"
                    + "Enter your choice:"));

            switch (choice) {

                // ================= WATER BILLING =================
                case 1:

                    String regNoW = JOptionPane.showInputDialog("Enter Registration Number:");
                    int unitsW = Integer.parseInt(JOptionPane.showInputDialog("Enter Water Units Consumed:"));

                    double totalW = 0;
                    double individualW = 0;
                    double otherW = 0;

                    if (unitsW <= 500) {
                        individualW = unitsW * 100;
                    } 
                    else if (unitsW <= 1000) {
                        individualW = (500 * 100) + ((unitsW - 500) * 150);
                    } 
                    else if (unitsW <= 1500) {
                        individualW = (500 * 100)
                                + (500 * 150)
                                + ((unitsW - 1000) * 200);
                    } 
                    else {
                        individualW = (500 * 100)
                                + (500 * 150)
                                + (500 * 200)
                                + ((unitsW - 1500) * 250);
                    }

                    totalW = individualW + 30;

                    if (totalW > 1000) {
                        totalW = totalW + (0.20 * totalW);
                    }

                    totalW = totalW + 300;

                    otherW = totalW - individualW;

                    JOptionPane.showMessageDialog(null,
                            "WATER BILLING\n"
                            + "Registration No: " + regNoW + "\n"
                            + "Units: " + unitsW + "\n"
                            + "Individual Charges: $" + individualW + "\n"
                            + "Other Charges: $" + otherW + "\n"
                            + "Total Amount: $" + totalW);

                    // SAVE WATER FILE
                    try {
                        FileWriter waterFile = new FileWriter("WaterBillingRecords.txt", true);

                        waterFile.write("WATER BILLING\n");
                        waterFile.write("Registration No: " + regNoW + "\n");
                        waterFile.write("Units: " + unitsW + "\n");
                        waterFile.write("Individual Charges: $" + individualW + "\n");
                        waterFile.write("Other Charges: $" + otherW + "\n");
                        waterFile.write("Total Amount: $" + totalW + "\n");
                        waterFile.write("------------------------------------\n");

                        waterFile.close();

                        JOptionPane.showMessageDialog(null, "Water record saved!");

                    } catch (IOException e) {
                        JOptionPane.showMessageDialog(null, "Error saving water file");
                    }

                    break;

                // ================= ELECTRICITY BILLING =================
                case 2:

                    String regNoE = JOptionPane.showInputDialog("Enter Registration Number:");
                    int unitsE = Integer.parseInt(JOptionPane.showInputDialog("Enter Electricity Units Consumed:"));

                    double totalE = 0;
                    double individualE = 0;
                    double otherE = 0;

                    if (unitsE <= 100) {
                        individualE = unitsE * 60;
                    } 
                    else if (unitsE <= 200) {
                        individualE = (100 * 60)
                                + ((unitsE - 100) * 80);
                    } 
                    else if (unitsE <= 300) {
                        individualE = (100 * 60)
                                + (100 * 80)
                                + ((unitsE - 200) * 90);
                    } 
                    else {
                        individualE = (100 * 60)
                                + (100 * 80)
                                + (100 * 90)
                                + ((unitsE - 300) * 120);
                    }

                    totalE = individualE + 100;

                    if (totalE > 500) {
                        totalE = totalE + (0.15 * totalE);
                    }

                    totalE = totalE + 100;

                    otherE = totalE - individualE;

                    JOptionPane.showMessageDialog(null,
                            "ELECTRICITY BILLING\n"
                            + "Registration No: " + regNoE + "\n"
                            + "Units: " + unitsE + "\n"
                            + "Individual Charges: $" + individualE + "\n"
                            + "Other Charges: $" + otherE + "\n"
                            + "Total Amount: $" + totalE);

                    // SAVE ELECTRICITY FILE
                    try {
                        FileWriter electricityFile = new FileWriter("ElectricityBillingRecords.txt", true);

                        electricityFile.write("ELECTRICITY BILLING\n");
                        electricityFile.write("Registration No: " + regNoE + "\n");
                        electricityFile.write("Units: " + unitsE + "\n");
                        electricityFile.write("Individual Charges: $" + individualE + "\n");
                        electricityFile.write("Other Charges: $" + otherE + "\n");
                        electricityFile.write("Total Amount: $" + totalE + "\n");
                        electricityFile.write("------------------------------------\n");

                        electricityFile.close();

                        JOptionPane.showMessageDialog(null, "Electricity record saved!");

                    } catch (IOException e) {
                        JOptionPane.showMessageDialog(null, "Error saving electricity file");
                    }

                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Invalid choice!");
            }

            answer = JOptionPane.showInputDialog("Do you want to bill another customer? (yes/no)");

        } while (answer.equalsIgnoreCase("yes"));

        JOptionPane.showMessageDialog(null, "Thank you for using Electrogaz Billing System.");
    }
}