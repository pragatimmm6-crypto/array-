/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
public class Q11_JaggedTriangle {
    public static void main(String[] args) {
        int n = 4;                       // number of rows
        int[][] jagged = new int[n][];   // each row has different length
        int num = 1;

        for (int i = 0; i < n; i++) {
            jagged[i] = new int[i + 1];  // row i has i+1 elements
            for (int j = 0; j <= i; j++)
                jagged[i][j] = num++;
        }

        for (int[] row : jagged) {
            for (int v : row) System.out.print(v + " ");
            System.out.println();
        }
    }
}
