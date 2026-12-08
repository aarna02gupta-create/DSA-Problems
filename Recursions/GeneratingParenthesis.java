import java.util.ArrayList;
import java.util.List;

public class GeneratingParenthesis {

    // Job 2: check one string
    public boolean isValid(String s) { // public boolean methodname(paramtertype paramtername)
        int balance = 0;
        for (char c : s.toCharArray()) { // s.toCharArray() converts it into a char[] array,and arrays can be looped
                                         // over
            if (c == '(') {
                balance++;
            } else {
                balance--;
            }
            if (balance < 0) {
                return false;
            }
        }
        return balance == 0;
    }

    // Job 1: build all strings of length 2n
    // cur is the current string being built, n is the number of pairs of
    // parentheses
    // res is the list of valid combinations found so far.

    public void gen(StringBuilder cur, int n, List<String> res) {
        if (cur.length() == 2 * n) { // all boxes filled
            if (isValid(cur.toString())) { // String is full-length, so ask "is it valid?"
                res.add(cur.toString()); // if valid, add to the list
            }
            return;
        }
        // appends'(', explores all completions from that state,then deletes the last
        // character so cur returns to its pre-call state.

        cur.append('('); // try ( in next box
        gen(cur, n, res);
        cur.deleteCharAt(cur.length() - 1); // erase it

        cur.append(')'); // try ) in same box
        gen(cur, n, res);
        cur.deleteCharAt(cur.length() - 1); // erase it
    }

    // for generating all valid combinations
    public List<String> generateParenthesis(int n) {

        // Because res is a list object(a reference), passing it into gen ,lets gen add
        // valid strings directly into this same list
        List<String> res = new ArrayList<>(); // Creates an empty ArrayList named res to hold the finished, valid
                                              // strings
        gen(new StringBuilder(), n, res); // Build every string, passing the list along
        return res;
    }

    public static void main(String[] args) {
        GeneratingParenthesis obj = new GeneratingParenthesis();
        int n = 2; // Example input
        System.out.println(obj.generateParenthesis(n));
    }
}