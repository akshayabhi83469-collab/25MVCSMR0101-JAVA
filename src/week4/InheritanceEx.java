package week4;

class Akshay {
    int height() {
        return 510;
    }
}

class Abhi extends Akshay {
    int height() {
        return 6;
    }
}

public class InheritanceEx {
    public static void main(String[] args) {

        Abhi obj = new Abhi();
        System.out.println(obj.height());

    }
}
/*
Inheritance
acquiring properties & methods from 1 class to another class
total 5
single
multi level
Hierarchial

java doesnt support multiple&Hybrid
 */
