import java.util.ArrayList;
import java.util.List;

// Public classes are the building blocks of Java programs. This class represents
// an object that stores no data and provides combination-sum operations.
public class combinationSum {

    // A public method can be called from an object of this class.
    // List<List<Integer>> is the return type: a list containing result lists.
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        // ArrayList implements the List interface and creates a resizable array.
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, 0, new ArrayList<>(), result);
        return result;
    }

    // A private helper method is accessible only inside this class.
    // This method calls itself (recursion) to build every possible combination.
    private void backtrack(int[] candidates, int target, int start, int sum,
                           List<Integer> path, List<List<Integer>> result) {
        // Stop before exploring a branch whose sum has passed the target.
        if (sum > target) {
            return;
        }

        // Save a copy of the path when the exact target is reached.
        if (sum == target) {
            result.add(new ArrayList<>(path));
            return;
        }

        // Loop over the remaining candidates. Starting at 'start' avoids
        // repeated permutations and allows this candidate to be reused.
        for (int i = start; i < candidates.length; i++) {
            path.add(candidates[i]); // Choose one value.
            backtrack(candidates, target, i, sum + candidates[i], path, result);
            path.remove(path.size() - 1); // Backtrack: undo the last choice.
        }
    }

    // The main method is the entry point of a Java application.
    // For the example input, candidates = [2, 3, 6, 7] and target = 7.
    public static void main(String[] args) {
        int[] candidates = {2, 3, 6, 7};
        int target = 7;

        // static main() has no object, so we create an object to call the
        // instance method. This demonstrates basic Java OOP: object creation.
        combinationSum solver = new combinationSum();
        List<List<Integer>> combinations = solver.combinationSum(candidates, target);

        System.out.println("Input: candidates = [2, 3, 6, 7], target = " + target);
        System.out.println("Output: " + combinations);
    }
}