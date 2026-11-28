/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
import java.util.Arrays;
import java.util.HashSet;

public class Q07_PairSum {

    // Approach 1: Two pointers (array must be sorted)
    static void twoPointer(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                System.out.println("Two Pointer: " + arr[left] + " + " + arr[right] + " = " + target);
                return;
            } else if (sum < target) left++;
            else right--;
        }
        System.out.println("Two Pointer: no pair found");
    }

    // Approach 2: HashSet (works on unsorted too)
    static void hashSet(int[] arr, int target) {
        HashSet<Integer> seen = new HashSet<>();
        for (int n : arr) {
            int need = target - n;
            if (seen.contains(need)) {
                System.out.println("HashSet:     " + need + " + " + n + " = " + target);
                return;
            }
            seen.add(n);
        }
        System.out.println("HashSet:     no pair found");
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;
        System.out.println("Array: " + Arrays.toString(arr) + ", Target = " + target);
        twoPointer(arr, target);
        hashSet(arr, target);
    }
}
// Two pointer: O(n), O(1) space (sorted only) | HashSet: O(n), O(n) space
