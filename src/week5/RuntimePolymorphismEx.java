package week5;

class AkshayDad {

    void laddu() {
        System.out.println("AkshayDad won");
    }

}

class Akshay extends AkshayDad {
    void laddu() {
        System.out.println("Akshay won");
    }

    void jumka() {
        System.out.println("lakme jumka");

    }

}


public class RuntimePolymorphismEx {
    public static void main(String[] args) {

//        AkshayDad obj1 = new AkshayDad();
//        Akshay obj2 = new Akshay();


        AkshayDad obj = new Akshay();
        obj.laddu();

        Akshay obj3 = new Akshay();
        obj3.jumka();

    }
}
/*
AkshayDad obj = new Akshay();
refrence            actual object
 */