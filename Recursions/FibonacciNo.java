public class FibonacciNo {

    public static int fibonacci(int n) {
        if (n == 0 || n == 1) {
            return n;
        }
        int ans = fibonacci(n - 1) + fibonacci(n - 2);
        return ans;
    }

    public static void main(String[] args) {
        for (int i = 0; i <= 5; i++) {
            System.out.println("fib(" + i + ") = " + fibonacci(i));
        }
    }
}