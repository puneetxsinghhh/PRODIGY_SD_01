// Task-01: Temperature Conversion Program
// Intern: Puneet Bhatt
// Organization: Prodigy InfoTech

import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Temperature Conversion Program ===");

        System.out.print("Enter temperature value: ");
        double temperature = sc.nextDouble();

        System.out.print("Enter unit (C/F/K): ");
        char unit = sc.next().toUpperCase().charAt(0);

        if (unit == 'C') {
            double fahrenheit = (temperature * 9 / 5) + 32;
            double kelvin = temperature + 273.15;

            System.out.println("Fahrenheit: " + fahrenheit);
            System.out.println("Kelvin: " + kelvin);

        } else if (unit == 'F') {
            double celsius = (temperature - 32) * 5 / 9;
            double kelvin = celsius + 273.15;

            System.out.println("Celsius: " + celsius);
            System.out.println("Kelvin: " + kelvin);

        } else if (unit == 'K') {
            double celsius = temperature - 273.15;
            double fahrenheit = (celsius * 9 / 5) + 32;

            System.out.println("Celsius: " + celsius);
            System.out.println("Fahrenheit: " + fahrenheit);

        } else {
            System.out.println("Invalid unit! Please enter C, F, or K.");
        }

        sc.close();
    }
}
git status
