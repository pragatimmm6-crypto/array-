/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
#include <iostream>
using namespace std;

int main() {
    int m[2][3] = {
        {1, 2, 3},
        {4, 5, 6}
    };
    int rows = 2, cols = 3;
    int t[3][2];

    for (int i = 0; i < rows; i++)
        for (int j = 0; j < cols; j++)
            t[j][i] = m[i][j];

    cout << "Original:" << endl;
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) cout << m[i][j] << " ";
        cout << endl;
    }

    cout << "Transpose:" << endl;
    for (int i = 0; i < cols; i++) {
        for (int j = 0; j < rows; j++) cout << t[i][j] << " ";
        cout << endl;
    }
    return 0;
}
// Time: O(r*c) | Space: O(r*c)
