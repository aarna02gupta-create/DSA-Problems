public class MinBitflipstoconvertAno {
    public int FindminBitFlips(int start, int goal) {
        int xor = start ^ goal;
        int count = 0;
        while (xor != 0) {
            count += xor & 1;
            xor = xor >> 1;
        }
        return count;

    }

    public static void main(String[] args) {
        MinBitflipstoconvertAno obj = new MinBitflipstoconvertAno();
        int start = 10;
        int goal = 7;
        int result = obj.FindminBitFlips(start, goal);
        System.out.println(result);
    }
}