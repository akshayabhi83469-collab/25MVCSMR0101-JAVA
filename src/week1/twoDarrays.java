package week1;

public class twoDarrays {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2},
                {3, 4}
        };
        for (int[] nums : arr) {
            for (int num : nums) {
                System.out.println(num);
            }
            System.out.println();
        }
    }
}