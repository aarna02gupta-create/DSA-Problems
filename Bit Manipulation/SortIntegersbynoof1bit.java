import java.util.Arrays;

public class SortIntegersbynoof1bit {
    private int countBits(int num) { // helper: counts the 1s in one number
        int count = 0; // no 1s counted yet
        while (num != 0) { // repeat while any 1 bit is left
            num = num & (num - 1); // erase the lowest 1 bit
            count++; // count the bit just erased
        }
        return count;
    }

    public int[] sortByBits(int[] arr) { // main function: sorts the array by number of 1 bits
        // convert int array to Integer array so we can use a comparator
        Integer[] nums = new Integer[arr.length]; // object array, needed for a comparator

        for (int i = 0; i < arr.length; i++) { // visit every index
            nums[i] = arr[i]; // copy int into Integer array
        }
        Arrays.sort(nums, (a, b) -> { // sort using our rule for any pair a, b
            int countA = countBits(a); // number of 1s in a
            int countB = countBits(b); // number of 1s in b
            if (countA == countB) { // tie in bit count
                return a - b; // smaller value goes first
            }
            return countA - countB; // otherwise fewer 1s goes first
        });

        for (int i = 0; i < arr.length; i++) { // visit every index again
            arr[i] = nums[i]; // copy sorted values back
        }
        return arr; // return the sorted array
    }

    public static void main(String[] args) {
        SortIntegersbynoof1bit sorter = new SortIntegersbynoof1bit();
        int[] arr = { 0, 1, 2, 3, 4, 5, 6, 7, 8 };
        System.out.println(Arrays.toString(sorter.sortByBits(arr))); // Output: [0, 1, 2, 4, 8, 3, 5, 6, 7]
    }
}