package week6;
//abstract method
//concrete method(Implementation)

abstract class Varun {
    abstract void carEngine();

    void brake() {
        System.out.println("i know brakes");
    }
}

class Basvaraj extends Varun {

    @Override
    void carEngine() {
        System.out.println("bmw car engine");

    }
}

public class AbstractionExample {
    public static void main(String[] args) {

        Varun obj = new Basvaraj();
        obj.carEngine();
        obj.brake();

    }
}
/*
Abstraction - 2 types

1.abstract class
2.interface

hiding implementation,showing only essential parts

Note:
if there is 1 abstract class or 1 interface
there should be atleast 1 class which implement it
 */
