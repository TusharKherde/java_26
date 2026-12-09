import java.util.*;
public class c1_SET4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("UNIT CONVERSION");
        System.out.println("_________________________________________________");
        System.out.println("Celcius to Fahrenheit & Fahrenheit to Celsius: ");
        System.out.println("Give your temperature in Celsius : ");
        double celsius = sc.nextDouble();
        double fahrenheit = (celsius * 9/5) + 32;
        System.out.println("Fahrenheit : " + fahrenheit);
        System.out.println("Give your temperature in Fahrenheit : ");
        double fahrenheitInput = sc.nextDouble();
        double celsiusInput = (fahrenheitInput - 32) * 5/9;
        System.out.println("Celsius : " + celsiusInput);
        System.out.println("_________________________________________________");

        System.out.println("Kilometer into meter and Centimeter: ");
        System.out.println("Give your distance in Kilometers : ");
        double kilometers = sc.nextDouble();
        double meters = kilometers * 1000;
        double centimeters = kilometers * 100000;
        System.out.println("Meters : " + meters);
        System.out.println("Centimeters : " + centimeters);
        System.out.println("Give your distance in meters : ");
        double metersInput = sc.nextDouble();
        double kilometersFromMeters = metersInput / 1000;
        System.out.println("Kilometers : " + kilometersFromMeters);
        System.out.println("_________________________________________________");

        System.out.println("Hours into Minutes and Seconds: ");
        System.out.println("Give your time in Hours : ");
        double hours = sc.nextDouble();
        double minutes = hours * 60;
        double seconds = hours * 3600;
        System.out.println("Minutes : " + minutes);
        System.out.println("Seconds : " + seconds);
        System.out.println("Give your time in Seconds : ");
        double secondsInput = sc.nextDouble();
        double hoursFromSeconds = secondsInput / 3600;
        double minutesFromSeconds = secondsInput / 60;
        System.out.println("Minutes : " + minutesFromSeconds);
        System.out.println("Hours : " + hoursFromSeconds);
        System.out.println("_________________________________________________");

        System.out.println("Kilograms into Grams and Milligrams: ");
        System.out.println("Give your weight in Kilograms : ");
        double kilograms = sc.nextDouble();
        double grams = kilograms * 1000;
        System.out.println("Grams : " + grams);
        System.out.println("Give your weight in Grams : ");
        double gramsInput = sc.nextDouble();
        double kilogramsFromGrams = gramsInput / 1000;
        System.out.println("Kilograms : " + kilogramsFromGrams);
        System.out.println("_________________________________________________");

        System.out.println("Inches into Centimeters: ");
        System.out.println("Give your length in Inches : ");
        double inches = sc.nextDouble();
        double centimeter = inches * 2.54;
        System.out.println("Centimeters : " + centimeter);
        System.out.println("_________________________________________________");

        System.out.println("Feet into meters: ");
        System.out.println("Give your length in Feet : ");
        double feet = sc.nextDouble();
        double meter = feet * 0.3048;
        System.out.println("Meters : " + meter);
        System.out.println("_________________________________________________");

    }
}