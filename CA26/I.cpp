#include <iostream>
#include <string>
#include <cctype>

using namespace std;

int main() {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);

    string s;
    if (cin >> s) {
        int count = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            s[i] = tolower(s[i]);
        }

        for (int i = 0; i <= n - 4; i++) {
            if (s[i] == 'g' && s[i+1] == 'a' && s[i+2] == 'a' && s[i+3] == 'b') {
                count++;
            }
        }

        cout << count << "\n";
    }

    return 0;
}