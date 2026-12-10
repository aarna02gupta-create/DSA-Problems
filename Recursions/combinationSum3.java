import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class combinationSum3 {
    public List<List<Integer>> findCombinations(int k, int n) {
        List<Integer> path = new ArrayList<>(); // Create a list to store the current combination being explored
        List<List<Integer>> result = new ArrayList<>(); // Create a list to store all valid combinations found
        Backtrack(k, n, 1, 0, path, result);
        return result; // Return the list of valid combinations
    }

    private void Backtrack(int k, int n, int start, int sum, List<Integer> path, List<List<Integer>> result) {

        if (path.size() == k && sum == n) {
            result.add(new ArrayList<>(path)); // found a valid group, save a copy
            return;
        }
        if (path.size() > k || sum > n) {
            return; // Stop exploring this path if it exceeds the size or sum constraints
        }
        for (int i = start; i <= 9; i++) {
            path.add(i); // Choose the current number
            Backtrack(k, n, i + 1, sum + i, path, result); // Explore further with the updated sum and path,
                                                           // moving to the next number
            path.remove(path.size() - 1); // Backtrack: undo the last choice to explore other combinations
        }
    }

    public static void main(String[] args) {
        int k = 3; // Number of numbers to choose
        int n = 7; // Target sum

        combinationSum3 solver = new combinationSum3(); // Create an instance of the class
        List<List<Integer>> combinations = solver.findCombinations(k, n); // Find all valid combinations

        System.out.println("input k: " + k + ", n: " + n);
        System.out.println(combinations); // Print the valid combinations found
    }
}