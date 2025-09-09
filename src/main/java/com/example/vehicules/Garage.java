package com.example.vehicules;

import java.util.ArrayList;

public class Garage {
    private ArrayList<Vehicle> vehicles = new ArrayList<Vehicle>();

    public Garage(ArrayList<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }
    public void showVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("Le garage est vide.");
        } else {
            System.out.println("Véhicules dans le garage :");
            for (Vehicle v : vehicles) {
                v.seeDetails();
            }
        }
    }

    public int getNbVehicles() {
        return vehicles.size();
    }

    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }

}


