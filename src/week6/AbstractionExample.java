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
there should be 1 class atleast which implement it

------------------------------------------------------------------------------------------------------------
abstract class

can have instance variables
contain constructor
supports only single inheritance
uses extends keyword
can have abstract or concrete methods
instance & static variable
cannot create object
---------------------------------------------------------------------------
interface

only public static final variable
no constructor
supports only single inheritance
uses implements keyword
can have abstract & private,default,static methods
constants only
cannot create object


 */
