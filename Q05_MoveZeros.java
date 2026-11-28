/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
import java.util.Arrays;

public class Q05_MoveZeros {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12, 0, 5};
        System.out.println("Before: " + Arrays.toString(arr));

        int pos = 0;                    // next position for a non-zero
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[pos];
                arr[pos] = temp;
                pos++;
            }
        }
        System.out.println("After:  " + Arrays.toString(arr));
    }
}
// Time: O(n) | Space: O(1) | keeps order of non-zeros
