package com.napier.evelyn;

public class Car {
    String brand;
    String model;
    int year;

    public static void main(String[] args) {
        // Create a car object
        Car myCar = new Car();
        myCar.brand = "Toyota";
        myCar.model = "Corolla";
        myCar.year = 2020;

        // Print car information
        System.out.println("Car brand: " + myCar.brand);
        System.out.println("Car model: " + myCar.model);
        System.out.println("Car year: " + myCar.year);
    }
}
