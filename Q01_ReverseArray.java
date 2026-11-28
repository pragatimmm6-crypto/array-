/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
import java.util.Arrays;

public class Q01_ReverseArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Before: " + Arrays.toString(arr));

        int left = 0, right = arr.length - 1;
        while (left < right) {          // swap ends, move inward
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        System.out.println("After:  " + Arrays.toString(arr));
    }
}
// Time: O(n) | Space: O(1)
