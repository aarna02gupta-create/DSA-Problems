public class ChecksortedArray {
    public static boolean isSorted(int[] nums) { // check if the array is sorted in non-decreasing order
        int n = nums.length;
        int drops = 0; // counter for places where a number is bigger than the one after it.
        for (int i = 0; i < n; i++) { // check each number in the array
            int next = (i + 1) % n; // get the next number in the array, wrapping around to the start if necessary
            if (nums[i] > nums[next]) { // if the current number is bigger than the next one, increment the drops
                                        // counter
                drops++;
            }
            if (drops > 1)
                return false;
        }
        return true; // if there is at most one drop, the array is sorted in non-decreasing order
    }

    public static void main(String[] args) {
        int[] array = new int[] { 3, 5 };
        System.out.println(isSorted(array));
    }
}