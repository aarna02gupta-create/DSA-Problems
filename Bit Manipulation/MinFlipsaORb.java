public class MinFlipsaORb {
    public int minFlips(int a, int b, int c) {
        int flips = 0;
        while (a > 0 || b > 0 || c > 0) { // iterate until all numbers are reduced to 0
            if ((c & 1) == 1) { // if the last bit of c is 1
                if ((a & 1) == 0 && (b & 1) == 0) { // if the last bit of a is 0 and the last bit of b is 0, one flip is
                                                    // needed
                    flips++;
                }
            } else { // if the last bit of c is 0
                if ((a & 1) == 1)
                    flips++;
                if ((b & 1) == 1)
                    flips++;
            }
            a >>= 1; // right shift a by 1 to process the next bit
            b >>= 1; // right shift b by 1 to process the next bit
            c >>= 1; // right shift c by 1 to process the next bit
        }
        return flips;
    }

    public static void main(String[] args) {
        MinFlipsaORb obj = new MinFlipsaORb();
        int a = 2, b = 6, c = 5;
        System.out.println("Minimum flips required: " + obj.minFlips(a, b, c));
    }
}