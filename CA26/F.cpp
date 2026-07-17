#include <iostream>
#include <vector>
#include <algorithm>

using namespace std;

// โครงสร้างข้อมูลสำหรับเก็บเวลาของแต่ละฝูงเป็ด
struct DuckGang {
    int start;
    int end;
};

bool compareDuckGangs(const DuckGang& a, const DuckGang& b) {
    if (a.end != b.end) {
        return a.end < b.end;
    }
    return a.start < b.start;
}

int main() {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);

    int n;
    if (!(cin >> n)) return 0;

    vector<DuckGang> gangs(n);
    for (int i = 0; i < n; ++i) {
        cin >> gangs[i].start >> gangs[i].end;
    }

    sort(gangs.begin(), gangs.end(), compareDuckGangs);

    int count = 0;
    int current_end = -1;

    for (int i = 0; i < n; ++i) {
        if (gangs[i].start >= current_end) {
            count++;
            current_end = gangs[i].end;
        }
    }

    cout << count << "\n";

    return 0;
}