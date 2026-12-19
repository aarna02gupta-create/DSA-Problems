//Given an integer array nums where every element appears 
// three times except for one, which appears exactly once. Find the single element and return it.
public class SingleNumber2 {
    public int findSingleNumber(int[] nums) {
        int result = 0;
        for (int i = 0; i < 32; i++) { // iterate through each bit position
            int count = 0;
            for (int j = 0; j < nums.length; j++) { // iterate through each number in the array
                if ((nums[j] & (1 << i)) != 0) { // is bit i of nums[j] is 1 then increase count
                    count++;
                }
                if (count % 3 == 1) { // if count is not divisible by 3 then set the ith bit of result
                    result |= (1 << i); // set the ith bit of result
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        SingleNumber2 singleNumber2 = new SingleNumber2();
        int[] nums = { 2, 2, 3, 2 };
        System.out.println(singleNumber2.findSingleNumber(nums)); // Output: 3
    }
}
