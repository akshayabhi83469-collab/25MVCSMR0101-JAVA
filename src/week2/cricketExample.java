package week2;

class Cricket {
    int overs;

    void bowling() {
        System.out.println("virat is mine");
    }
}

public class cricketExample {
    public static void main(String[] args) {
        Cricket obj = new Cricket();
        obj.overs = 20;
        obj.bowling();

    }
}