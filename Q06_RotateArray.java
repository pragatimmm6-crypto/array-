/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
import java.util.Arrays;

public class Q06_RotateArray {
    static void reverse(int[] a, int l, int r) {
        while (l < r) {
            int t = a[l]; a[l] = a[r]; a[r] = t;
            l++; r--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        int n = arr.length;
        k = k % n;                      // handle k > n

        System.out.println("Before: " + Arrays.toString(arr));

        // Right rotation by k using reversal algorithm
        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);

        System.out.println("After rotating right by " + k + ": " + Arrays.toString(arr));
    }
}
// Time: O(n) | Space: O(1)
