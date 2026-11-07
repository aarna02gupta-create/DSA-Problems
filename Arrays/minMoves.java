import java.util.Arrays;

public class minMoves {
    public static int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int midIndex = nums.length / 2; // an index
        int target = nums[midIndex]; // a value
        long moves = 0;
        for (int i = 0; i < nums.length; i++) {
            moves += Math.abs(nums[i] - target);
        }

        return (int) moves;
    }

    public static void main(String[] args) {
        int[] array = new int[] { 1, 2, 3, 10 };
        System.out.println(minMoves2(array));
    }
}
