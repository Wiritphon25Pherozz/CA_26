#include <iostream>

using namespace std;

int main() {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);

    long long a, d, n;
    if (cin >> a >> d >> n) {
        long long total_bread = n * (2LL * a + (n - 1) * d) / 2;
        
        cout << total_bread << "\n";
    }

    return 0;
}