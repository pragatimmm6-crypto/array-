/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
public class Q10_RowColSum {
    public static void main(String[] args) {
        int[][] m = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int rows = m.length, cols = m[0].length;

        for (int i = 0; i < rows; i++) {
            int sum = 0;
            for (int j = 0; j < cols; j++) sum += m[i][j];
            System.out.println("Sum of row " + i + ": " + sum);
        }

        for (int j = 0; j < cols; j++) {
            int sum = 0;
            for (int i = 0; i < rows; i++) sum += m[i][j];
            System.out.println("Sum of column " + j + ": " + sum);
        }
    }
}
// Time: O(r*c)
