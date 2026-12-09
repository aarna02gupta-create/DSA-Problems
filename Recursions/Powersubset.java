import java.util.ArrayList;
import java.util.List;

public class Powersubset {
    public List<List<Integer>> subset(int[] nums) { // make a method called subsets,which takes an int array called nums
                                                    // & gives back a list of lists
        List<List<Integer>> ans = new ArrayList<>(); // create an empty list of lists called ans

        ans.add(new ArrayList<>()); // Base case: add one empty subset. ans = [[]]
        for (int i = 0; i < nums.length; i++) {
            int size = ans.size(); // remember how many subsets exist NOW

            for (int j = 0; j < size; j++) { // for each OLD subset
                List<Integer> temp = new ArrayList<>(ans.get(j)); // copy old subset into a new list called temp
                temp.add(nums[i]);
                ans.add(temp);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Powersubset result = new Powersubset();
        int[] nums = { 1, 2, 3 };
        List<List<Integer>> subsets = result.subset(nums);
        System.out.println(subsets);
    }
}