package week6;

import javax.print.DocFlavor;

abstract class Vehicle {
    String name;
    String color;

    public Vehicle(String name, String color) {
        this.name = name;
        this.color = color;
    }

    abstract void start();
}

class Bike extends Vehicle {

    public Bike(String name, String color) {
        super(name, color);
    }

    @Override
    void start() {
        System.out.println("bike started");
    }
}

public class VehicleExample {
    public static void main(String[] args) {

        Vehicle obj = new Bike("splendor", "blue");
        obj.start();

    }
}
