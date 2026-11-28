/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
#include <iostream>
using namespace std;

int main() {
    int arr[] = {0, 1, 0, 3, 12, 0, 5};
    int n = sizeof(arr) / sizeof(arr[0]);

    cout << "Before: ";
    for (int i = 0; i < n; i++) cout << arr[i] << " ";

    int pos = 0;                        // next position for a non-zero
    for (int i = 0; i < n; i++) {
        if (arr[i] != 0) {
            swap(arr[i], arr[pos]);
            pos++;
        }
    }

    cout << "\nAfter:  ";
    for (int i = 0; i < n; i++) cout << arr[i] << " ";
    cout << endl;
    return 0;
}
// Time: O(n) | Space: O(1) | keeps order of non-zeros
