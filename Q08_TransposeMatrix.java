/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
public class Q08_TransposeMatrix {
    public static void main(String[] args) {
        int[][] m = {
            {1, 2, 3},
            {4, 5, 6}
        };
        int rows = m.length, cols = m[0].length;
        int[][] t = new int[cols][rows];

        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                t[j][i] = m[i][j];

        System.out.println("Original:");
        print(m);
        System.out.println("Transpose:");
        print(t);
    }

    static void print(int[][] a) {
        for (int[] row : a) {
            for (int v : row) System.out.print(v + " ");
            System.out.println();
        }
    }
}
// Time: O(r*c) | Space: O(r*c)
