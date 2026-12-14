public class maxproductof3elementsafterReplacement {
    public long maxProduct(int[] nums) {
        int first = 0;
        int second = 0;
        for (int num : nums) { // Iterate through each number in the array
            int x = Math.abs(num); // Get the absolute value of the current number
            if (x > first) {
                second = first;
                first = x;
            } else if (x > second) {
                second = x;
            }

        }
        return (long) first * second * 10000; // Return the product of the two largest absolute values
    }

    public static void main(String[] args) {
        int[] nums = { 5, 7, 0 };
        maxproductof3elementsafterReplacement obj = new maxproductof3elementsafterReplacement();
        long result = obj.maxProduct(nums);
        System.out.println(result);
    }
}