import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Subsets2 {

    public List<List<Integer>> subset(int[] nums) { // make a method called subsets,which takes an int array called nums
                                                    // & gives back a list of lists

        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>(); // create an empty list of lists called ans

        ans.add(new ArrayList<>());
        int start = 0; // where the newest number starts from
        for (int i = 0; i < nums.length; i++) {
            if (i == 0 || nums[i] != nums[i - 1]) {
                start = 0; // If the current number is different from the previous one, start from the
                           // beginning
            }
            int size = ans.size(); // remember how many subsets exist NOW

            for (int j = start; j < size; j++) { // for each OLD subset

                List<Integer> temp = new ArrayList<>(ans.get(j)); // copy old subset into a new list called temp
                temp.add(nums[i]);
                ans.add(temp);
            }
            start = size; // next number will start from the size of the current ans, to avoid duplicates
        }
        return ans;
    }

    public static void main(String[] args) {
        Subsets2 OBJ = new Subsets2();
        int[] nums = { 1, 6, 1 };
        List<List<Integer>> RESULT = OBJ.subset(nums);
        System.out.println(RESULT);
    }
}