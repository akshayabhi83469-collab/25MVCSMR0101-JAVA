package week6;
//abstract method
//concrete method(Implementation)

abstract class Varun {
    abstract void carEngine();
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

    }
}
/*
Abstraction - 2 types

1.abstract class
2.interface

hiding implementation,showing only essential parts
 */
