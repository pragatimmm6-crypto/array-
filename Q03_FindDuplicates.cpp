/**
 * Day 3 - Arrays Lab
 * Author: pragati
 */
#include <iostream>
#include <unordered_set>
using namespace std;

int main() {
    int arr[] = {4, 3, 2, 7, 8, 2, 3, 1, 4};
    int n = sizeof(arr) / sizeof(arr[0]);
    unordered_set<int> seen, duplicates;

    for (int i = 0; i < n; i++) {
        if (seen.count(arr[i]))         // already seen -> duplicate
            duplicates.insert(arr[i]);
        else
            seen.insert(arr[i]);
    }

    cout << "Duplicates: ";
    for (int d : duplicates) cout << d << " ";
    cout << endl;
    return 0;
}
// Time: O(n) | Space: O(n)
