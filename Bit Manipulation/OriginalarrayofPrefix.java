import java.util.Arrays;

public class OriginalarrayofPrefix {
    public int[] findArray(int[] pref) {
        int[] arr = new int[pref.length]; // New array for the answer,same size as the input.new int[n] creates n slots,
                                          // all 0 at first.
        arr[0] = pref[0]; //
        for (int i = 1; i < pref.length; i++) {
            arr[i] = pref[i] ^ pref[i - 1];
        }
        return arr;
    }

    public static void main(String[] args) {
        OriginalarrayofPrefix obj = new OriginalarrayofPrefix();
        int[] pref = { 5, 2, 0, 3, 1 };
        int[] arr = obj.findArray(pref);
        System.out.println(Arrays.toString(arr));
    }
}
