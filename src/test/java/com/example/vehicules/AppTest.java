package com.example.vehicules;

import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class AppTest {
    @Test
    public void CarTest(){
        Car car = new Car("Renault","clio 4", 2010);
        assertEquals("Car",car.getClass().getSimpleName());
    }
    @Test
    public void EmptyGarageTest() {
        Garage garage = new Garage(new ArrayList<>());
        assertEquals(0, garage.getNbVehicles());
        assertTrue(garage.getVehicles().isEmpty());
    }

    @Test
    public void ListSizeTest() {
        ArrayList<Vehicle> list = new ArrayList<>();
        list.add(new Vehicle("Toyota", "Yaris", 2005));
        list.add(new Vehicle("Renault", "Clio 2", 2010));

        Garage garage = new Garage(list);
        assertEquals(2, garage.getNbVehicles());
        assertEquals(2, garage.getVehicles().size());
    }
}
