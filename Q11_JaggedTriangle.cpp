/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
#include <iostream>
using namespace std;

int main() {
    int n = 4;                          // number of rows
    int** jagged = new int*[n];         // each row has different length
    int num = 1;

    for (int i = 0; i < n; i++) {
        jagged[i] = new int[i + 1];     // row i has i+1 elements
        for (int j = 0; j <= i; j++)
            jagged[i][j] = num++;
    }

    for (int i = 0; i < n; i++) {
        for (int j = 0; j <= i; j++) cout << jagged[i][j] << " ";
        cout << endl;
    }

    for (int i = 0; i < n; i++) delete[] jagged[i];   // free memory
    delete[] jagged;
    return 0;
}
