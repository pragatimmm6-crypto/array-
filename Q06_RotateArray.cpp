/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
#include <iostream>
using namespace std;

void reverseRange(int a[], int l, int r) {
    while (l < r) {
        swap(a[l], a[r]);
        l++; r--;
    }
}

int main() {
    int arr[] = {1, 2, 3, 4, 5, 6, 7};
    int n = sizeof(arr) / sizeof(arr[0]);
    int k = 3;
    k = k % n;                          // handle k > n

    cout << "Before: ";
    for (int i = 0; i < n; i++) cout << arr[i] << " ";

    // Right rotation by k using reversal algorithm
    reverseRange(arr, 0, n - 1);
    reverseRange(arr, 0, k - 1);
    reverseRange(arr, k, n - 1);

    cout << "\nAfter rotating right by " << k << ": ";
    for (int i = 0; i < n; i++) cout << arr[i] << " ";
    cout << endl;
    return 0;
}
// Time: O(n) | Space: O(1)
