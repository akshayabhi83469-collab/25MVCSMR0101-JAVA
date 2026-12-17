package week4;

class GrandMother {
    void chubby() {
        System.out.println("cubbiness");
    }

}

class Mother extends GrandMother {

}

class akshay extends Mother {
    void chubby() {
        System.out.println("more cubbiness");
    }

}

public class FamilyEx {
    public static void main(String[] args) {
        akshay obj = new akshay();
        obj.chubby();

    }
}
