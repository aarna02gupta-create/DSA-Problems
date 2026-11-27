public class sumofBeautyofSubstring {
    // Method that solves the problem: returns the sum of beauty of all substrings
    public static int beautySum(String s) {

        int n = s.length();
        int ans = 0;
        for (int i = 0; i < n; i++) { // i = starting index of the substring
            // fresh frequency array for each new start i
            // frequency[0] counts 'a', frequency[1] counts 'b', ... frequency[25] counts
            // 'z'
            int[] frequency = new int[26];
            // j = ending index of the substring, so the substring is s[i..j]
            for (int j = i; j < n; j++) {
                // add the new letter at position j into the counts
                // s.charAt(j) - 'a' converts the letter to a box number 0 to 25
                frequency[s.charAt(j) - 'a']++;
                int max = Integer.MIN_VALUE; // largest count seen so far (counts are never negative)
                int min = Integer.MAX_VALUE; // start min very big so any real count is smaller
                // check all 26 boxes of the frequency array
                for (int k = 0; k < 26; k++) {
                    // skip letters that do not appear in this substring
                    if (frequency[k] > 0) {
                        // keep the biggest count
                        max = Math.max(max, frequency[k]);
                        // keep the smallest count (only among letters that appear)
                        min = Math.min(min, frequency[k]);
                    }
                }
                // beauty of substring s[i..j] is max - min, add it to the total
                ans += max - min;
            }
        }
        return ans; // the final sum of beauty
    }

    // main is where Java starts running the program
    public static void main(String[] args) {

        String s = "aabcb"; // test input from the problem
        int result = beautySum(s); // call our method

        // print the result to the console
        System.out.println("Input: " + s);
        System.out.println("Output: " + result); // expected output: 5
    }
}