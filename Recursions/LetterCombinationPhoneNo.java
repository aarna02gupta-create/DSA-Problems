import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LetterCombinationPhoneNo {
    String digits; // (A) belongs to the class (a "field")

    Map<Character, String> map = new HashMap<>(); // Create a map to store the mapping of digits to letters
    List<String> result = new ArrayList<>(); // Create a list to store the resulting combinations

    public List<String> createCombinations(String digits) { // Method to find letter combinations for the given digits
        if (digits.length() == 0)
            return result; // If the input is empty, return an empty result list

        // "the digits variable of the class"
        this.digits = digits; // Store the input digits in an instance variable so that it can be accessed in
                              // the backtrack method
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        backtrack(0, new StringBuilder()); // Start the backtracking process from the first digit with an empty path
        return result;
    }

    // "walk down the tree, carrying two things"
    public void backtrack(int index, StringBuilder path) {

        // English: "if I've handled every digit, the path is a full answer"
        if (index == digits.length()) {
            result.add(path.toString()); // save the answer
            return; // stop going deeper
        }

        // English: "get the letters for the digit at this position"
        String letters = map.get(digits.charAt(index));

        // English: "try every letter of this digit, one by one"
        for (char c : letters.toCharArray()) {

            // English: "pick this letter"
            path.append(c);

            // English: "go down one level, to the next digit"
            backtrack(index + 1, path);

            // English: "undo the pick, so the next letter starts clean"
            path.deleteCharAt(path.length() - 1);
        }
    }

    public static void main(String[] args) {
        String digits = "23"; // Input digits for which we want to find letter combinations

        LetterCombinationPhoneNo solver = new LetterCombinationPhoneNo(); // Create an instance of the class
        List<String> combinations = solver.createCombinations(digits); // Find all letter combinations for the input
                                                                       // digits

        System.out.println("input digits: " + digits);
        System.out.println(combinations); // Print the resulting letter combinations
    }
}