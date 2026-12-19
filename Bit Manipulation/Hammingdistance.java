public class Hammingdistance {
    public int hammingDistance(int x, int y) {
        int n = x ^ y;
        int count = 0;
        while (n != 0) {
            n = n & n - 1; // this operation reduces the number of set bits by 1
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Hammingdistance obj = new Hammingdistance();
        int x = 1;
        int y = 4;
        int result = obj.hammingDistance(x, y);
        System.out.println(result);
    }
}
