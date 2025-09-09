package com.example.vehicules;

import java.util.ArrayList;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Car car1 = new Car("toyota", "ayrus",2005);
        Moto moto1 = new Moto("toyota", "meee",2009);
        ElectricCar car2 = new ElectricCar("ford", "focus", 2010);
        ElectricCar car3 = new ElectricCar("ford", "fiesta", 2018);

        car3.recharge(car3);

        ArrayList<Vehicle> list = new ArrayList<>();
        list.add(car1);
        list.add(moto1);
        list.add(car3);
        list.add(car2);

        Garage garage = new Garage(list);
        garage.showVehicles();
        System.out.println("Nombre de véhicules : " + garage.getNbVehicles());
    }
}
