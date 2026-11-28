/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
#include <iostream>
using namespace std;

int main() {
    int arr[] = {1, 2, 3, 4, 5};
    int n = sizeof(arr) / sizeof(arr[0]);

    cout << "Before: ";
    for (int i = 0; i < n; i++) cout << arr[i] << " ";

    int left = 0, right = n - 1;
    while (left < right) {          // swap ends, move inward
        swap(arr[left], arr[right]);
        left++;
        right--;
    }

    cout << "\nAfter:  ";
    for (int i = 0; i < n; i++) cout << arr[i] << " ";
    cout << endl;
    return 0;
}
// Time: O(n) | Space: O(1)
