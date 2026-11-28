/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
#include <iostream>
using namespace std;

int main() {
    int a[2][3] = {{1, 2, 3}, {4, 5, 6}};        // 2x3
    int b[3][2] = {{7, 8}, {9, 10}, {11, 12}};   // 3x2
    int r1 = 2, c1 = 3, r2 = 3, c2 = 2;

    if (c1 != r2) {
        cout << "Multiplication not possible: cols of A != rows of B" << endl;
        return 0;
    }

    int res[2][2] = {0};
    for (int i = 0; i < r1; i++)
        for (int j = 0; j < c2; j++)
            for (int k = 0; k < c1; k++)
                res[i][j] += a[i][k] * b[k][j];

    cout << "Result:" << endl;
    for (int i = 0; i < r1; i++) {
        for (int j = 0; j < c2; j++) cout << res[i][j] << "\t";
        cout << endl;
    }
    return 0;
}
// Time: O(r1*c1*c2)
