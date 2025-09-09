package com.example.vehicules;

public class Vehicle {
    String brand;
    String model;
    int year;

   public Vehicle(String marque, String model, int year) {
       this.brand = marque;
       this.model = model;
       this.year = year;
   }
    public String getMarque() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public void seeDetails() {
        System.out.println("Véhicule: " + brand + " " + model + " (" + year + ")");
    }

}
