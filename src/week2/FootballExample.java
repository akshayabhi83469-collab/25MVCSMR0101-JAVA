package week2;

class  Football {

    Football(){
        System.out.println("varun is playboy");
    }
    int players;

    void kick(){
        System.out.println("playing");
    }
}

public class FootballExample {
    public static void main(String[] args) {

        Football obj = new Football();
        obj.kick();

    }
}
