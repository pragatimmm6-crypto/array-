/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
public class Q09_MultiplyMatrices {
    public static void main(String[] args) {
        int[][] a = {{1, 2, 3}, {4, 5, 6}};      // 2x3
        int[][] b = {{7, 8}, {9, 10}, {11, 12}}; // 3x2

        int r1 = a.length, c1 = a[0].length, c2 = b[0].length;

        if (c1 != b.length) {
            System.out.println("Multiplication not possible: cols of A != rows of B");
            return;
        }

        int[][] res = new int[r1][c2];
        for (int i = 0; i < r1; i++)
            for (int j = 0; j < c2; j++)
                for (int k = 0; k < c1; k++)
                    res[i][j] += a[i][k] * b[k][j];

        System.out.println("Result:");
        for (int[] row : res) {
            for (int v : row) System.out.print(v + "\t");
            System.out.println();
        }
    }
}
// Time: O(r1*c1*c2)
