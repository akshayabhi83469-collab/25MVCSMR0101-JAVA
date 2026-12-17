package week1;

public class print1st10evennumbers {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 0; i < 30; i++) {
            if (i % 2 == 0) {
                if (count == 0) {
                    break;
                }
                System.out.println(i);
                count++;
            }
        }

    }
}