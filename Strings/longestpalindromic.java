public class longestpalindromic {
    // TOOL 1: your expand method, unchanged, on its own
    public static int expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1; // length of the palindrome
    }

    // TOOL 2: the main method, which calls expand from inside its loop
    public static String longestPalindrome(String s) {
        for (int c = 0; c < s.length(); c++) {
            // the two expand(...) calls go here, inside the loop
        }
        // return the best substring
        return "";
    }
}
public static void main(String[] args) {
        String input = "babad";
        String longestPalindromicSubstring = longestPalindrome(input);
        System.out.println("Longest Palindromic Substring: " + longestPalindromicSubstring);
    }
}
