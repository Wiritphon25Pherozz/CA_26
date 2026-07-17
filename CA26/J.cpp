#include <iostream>

using namespace std;

int main() {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);

    int n;
    if (cin >> n) {
        char pattern[] = {'G', 'A', 'B'};
        
        for (int i = 0; i < n; ++i) {
            cout << pattern[i % 3];
        }
        cout << "\n";
    }

    return 0;
}