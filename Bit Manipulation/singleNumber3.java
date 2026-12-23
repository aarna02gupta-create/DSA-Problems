public class singleNumber3 {
    public int[] singleNumber(int[] nums) {
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }
        int mask = xor ^ (xor & (xor - 1)); // Subtracting 1 flips the rightmost 1 to 0 and the zeros after it to 1.
        int a = 0, b = 0; // a and b will collect the two groups. Both start at 0
        for (int num : nums) {
            if ((num & mask) != 0) {
                a ^= num;
            } else {
                b ^= num;
            }
        }
        return new int[] { a, b }; // Return {a, b} = {3, 5}. Pairs cancelled inside their own group, leaving the
                                   // two single numbers.
    }

    public static void main(String[] args) {
        singleNumber3 solution = new singleNumber3();
        int[] nums = { 4, 1, 2, 1, 2, 3 };
        int[] result = solution.singleNumber(nums);
        System.out.println("The two single numbers are: " + result[0] + " and " + result[1]);
    }
}
