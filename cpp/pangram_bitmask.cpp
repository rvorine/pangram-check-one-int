#include <iostream>
#include <string>
using namespace std;

bool isPangram(const string& s) {
    int mask = 0;
    for (char ch : s) {
        if (ch >= 'a' && ch <= 'z')
            mask |= (1 << (ch - 'a'));
        else if (ch >= 'A' && ch <= 'Z')
            mask |= (1 << (ch - 'A'));
    }
    return mask == (1 << 26) - 1;
}

int main() {
    string s = "The quick brown fox jumps over the lazy dog";
    cout << (isPangram(s) ? "true" : "false") << endl;
    return 0;
}
