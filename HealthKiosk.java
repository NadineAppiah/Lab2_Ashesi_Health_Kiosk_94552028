//Name of the project: Ashesi Health Kiosk
//Author: Nadine Appiah
//Date created: 27/09/2025
//Purpose of the project:

import java.util.Scanner;
public class HealthKiosk {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //task 1
        char letter = Character.toUpperCase(input.nextLine().charAt(0));
        switch (letter) {
            case 'P':
                System.out.println("Pharmacy");
                break;
            case 'L':
                System.out.println("Lab");
                break;
            case 'T':
                System.out.println("Triage");
                break;
            case 'C':
                System.out.println("Counselling");
                break;
            default:
                System.out.println("Invalid service code");
        }
        //task 2
        System.out.println("Enter weight in kg");
        double weightInKg;
        System.out.println("Enter height in meters");
        double heightInMeters;
        double BMI;

        weightInKg = input.nextDouble();
        heightInMeters = input.nextDouble();
        BMI = weightInKg / (heightInMeters * heightInMeters);

        double roundedBMI = Math.round(BMI * 10) / 10.0;

        if (BMI < 18.5) {
            System.out.println("Underweight");
        } else if (BMI >= 18.5 && BMI <= 24.9) {
            System.out.println("Normal");
        } else if (BMI >= 25.0 && BMI <= 29.9) {
            System.out.println("Overweight");
        } else {
            System.out.println("Obese");
        }
        System.out.print("Enter the required dosage in mg");
        double dosageInMg;
        dosageInMg = input.nextDouble();
        double tablets = Math.ceil(dosageInMg / 250);
        System.out.println("Number of tablets: " + (int) tablets);

        System.out.print("Enter an angle in degrees");
        double angle = input.nextDouble();
        double angleInRadians = Math.toRadians(angle);

        double sinvalue = Math.sin(angle);
        double cosvalue = Math.cos(angle);


        double sinvalueRounded = Math.round(sinvalue * 1000) / 1000.0;
        double cosvalueRounded = Math.round(cosvalue * 1000) / 1000.0;

        //task 3
        char randomLetter = (char) ('A' + (int) (Math.random() * 26));

        int num1 = 3 + (int) (Math.random() * 7);
        int num2 = 3 + (int) (Math.random() * 7);
        int num3 = 3 + (int) (Math.random() * 7);
        int num4 = 3 + (int) (Math.random() * 7);

        String shortID = "" + randomLetter + num1 + num2 + num3 + num4;
        System.out.println("Short code is: " + shortID);

        if (shortID.length() != 5) {
            System.out.println("Invalid length");
        }else if (!Character.isLetter(shortID.charAt(0))) {
            System.out.println("first letter must a character");
        }else if (!(Character.isDigit(shortID.charAt(1)) &&
                    Character.isDigit(shortID.charAt(2)) &&
                    Character.isDigit(shortID.charAt(3)) &&
                    Character.isDigit(shortID.charAt(4)))) {
            System.out.println("Last number must be a digit.");
        } else {
            System.out.println("ID OK");
        }

        //task 4
        System.out.println("Enter your first name");
        String name = input.nextLine();
        char base = Character.toUpperCase(name.charAt(0));
        char shiftedletter = (char)('A' + (base - 'A' + 2) % 26);
        String last2Character = shortID.substring(shortID.length() - 2);

        String codeDisplay = shiftedletter + last2Character + "-" + roundedBMI;
        System.out.println("Display code: " + codeDisplay);

        //task 5
        System.out.println("Enter service: ");
        String hospitalservice = input.nextLine().toUpperCase();
        String summary;

        switch(hospitalservice) {
            case "PHARMACY":
                summary = "PHARMACY | ID= " + shortID + "| Code = "  + codeDisplay;
                break;
            case "TRIAGE":
                summary = "TRIAGE | ID= " + shortID + "| Code = "  + codeDisplay;
                break;
            case "LAB":
                summary = "LAB | ID= " + shortID + "| Code = "  + codeDisplay;
                break;
            case "COUNSELING":
                summary = "COUNSELING | ID= " + shortID + "| Code = "  + codeDisplay;
                break;
            default:
                summary = "Unknown hospital service";
        }
        System.out.println("Summary: " + summary);
    }
}