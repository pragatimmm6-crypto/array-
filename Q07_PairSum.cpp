/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
#include <iostream>
#include <unordered_set>
using namespace std;

// Approach 1: Two pointers (array must be sorted)
void twoPointer(int arr[], int n, int target) {
    int left = 0, right = n - 1;
    while (left < right) {
        int sum = arr[left] + arr[right];
        if (sum == target) {
            cout << "Two Pointer: " << arr[left] << " + " << arr[right] << " = " << target << endl;
            return;
        } else if (sum < target) left++;
        else right--;
    }
    cout << "Two Pointer: no pair found" << endl;
}

// Approach 2: HashSet (works on unsorted too)
void hashSet(int arr[], int n, int target) {
    unordered_set<int> seen;
    for (int i = 0; i < n; i++) {
        int need = target - arr[i];
        if (seen.count(need)) {
            cout << "HashSet:     " << need << " + " << arr[i] << " = " << target << endl;
            return;
        }
        seen.insert(arr[i]);
    }
    cout << "HashSet:     no pair found" << endl;
}

int main() {
    int arr[] = {2, 7, 11, 15};
    int n = sizeof(arr) / sizeof(arr[0]);
    int target = 9;

    cout << "Target = " << target << endl;
    twoPointer(arr, n, target);
    hashSet(arr, n, target);
    return 0;
}
// Two pointer: O(n), O(1) space (sorted only) | HashSet: O(n), O(n) space
