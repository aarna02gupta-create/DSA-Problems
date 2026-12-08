import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Combinationsum2 {
    // A public method can be called from an object of this class.
    // List<List<Integer>> is the return type: a list containing result lists.
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates); // Sort the candidates to handle duplicates and optimize the search.
        // ArrayList implements the List interface and creates a resizable array.
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, 0, new ArrayList<>(), result); // start picking: from index 0,sum is 0,picked
                                                                        // list is empty
        return result;
    }

    // A private helper method is accessible only inside this class.This method
    // calls itself (recursion) to build every possible combination.
    private void backtrack(int[] candidates, int target, int start, int sum, List<Integer> path,
            List<List<Integer>> result) {

        if (sum > target) { // Stop before exploring a branch whose sum has passed the target.
            return; // go back without saving
        }
        if (sum == target) {
            result.add(new ArrayList<>(path)); // Save a copy of the path when the exact target is reached.
            return;
        }

        // Loop over the remaining candidates. Starting at 'start'avoids repeated
        // permutations and allows this candidate to be reused
        for (int i = start; i < candidates.length; i++) {
            if (i > start && candidates[i] == candidates[i - 1]) { // Skip duplicates to avoid repeated combinations.
                continue; // Skip duplicates to avoid repeated combinations.
            }
            path.add(candidates[i]); // Choose one value.
            backtrack(candidates, target, i + 1, sum + candidates[i], path, result); // explore further with the updated
                                                                                     // sum
                                                                                     // and path, allowing the same
                                                                                     // candidate to be reused
            path.remove(path.size() - 1); // Backtrack: undo the last choice.
        }
    }

    public static void main(String[] args) {
        int[] candidates = { 10, 1, 2, 7, 6, 1, 5 };
        int target = 8;

        // static main() has no object, so we create an object to call the instance
        // method. This demonstrates basic Java OOP: object creation.
        Combinationsum2 solver = new Combinationsum2();
        List<List<Integer>> combinations = solver.combinationSum(candidates, target);

        System.out.println("input candidates: " + Arrays.toString(candidates) + ", target: " + target);
        System.out.println(combinations);
    }
}