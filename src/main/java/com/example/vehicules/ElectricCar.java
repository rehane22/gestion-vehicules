package com.example.vehicules;

public class ElectricCar extends Vehicle implements IElectric{
    public ElectricCar(String marque, String model, int year) {
        super(marque, model, year);
    }

    @Override
    public void recharge(Vehicle vehicle) {
        System.out.println("La voiture " + vehicle.brand + " " +vehicle.model + "se recharge ....");
    }
}
