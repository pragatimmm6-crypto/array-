/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
import java.util.HashSet;

public class Q03_FindDuplicates {
    public static void main(String[] args) {
        int[] arr = {4, 3, 2, 7, 8, 2, 3, 1, 4};
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int n : arr) {
            if (!seen.add(n))           // add() returns false if already present
                duplicates.add(n);
        }
        System.out.println("Duplicates: " + duplicates);
    }
}
// Time: O(n) | Space: O(n)
