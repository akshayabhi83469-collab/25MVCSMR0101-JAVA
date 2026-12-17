package week1;

public class swap2 {
    public static void main(String[] args) {
        int a = 5, b = 10;
        int gcd = GCD(a, b);
        int lcm = (a * b) / gcd;
        System.out.println(lcm);

    }
    static int GCD(int a, int b){
        while (b !=0) {

            int temp = a;
            b = a % b;
            a = temp;
        }
        return a ;


    }

}

