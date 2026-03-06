package weather;

import java.util.Scanner;

public class WeatherApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        WeatherReport weatherReport= new WeatherReport();
        while(true) {
            System.out.println("Please enter city name: ");
            String city = sc.nextLine().trim();
            System.out.println("Please enter Country code(IN, US, UK ");
            String country = sc.nextLine().trim();
            System.out.println("Please enter state: ");
            String state = sc.nextLine().trim();
            String result = weatherReport.getWeatherData(city, state, country);
            System.out.println("\nRaw API Response: ");
            System.out.println(result);
        }

    }

}
