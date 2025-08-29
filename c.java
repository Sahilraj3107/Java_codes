// #include <iostream>
// #include <unordered_set>
// #include <cmath>
// using namespace std;

// long long custom_pow(int base, int exponent) {
//     long long result = 1;
//     for (int i = 0; i < exponent; ++i) {
//         result *= base;
//     }
//     return result;
// }

// int main() {
//     int t;
//     cin >> t;
    
//     while (t--) {
//         int a, b, l;
//         cin >> a >> b >> l;
        
//         unordered_set<int> possible_ks;
        
//         for (int x = 0; ; x++) {
//             long long pow_a = custom_pow(a, x);
//             if (pow_a > l) break;
            
//             for (int y = 0; ; y++) {
//                 long long value = pow_a * custom_pow(b, y);
//                 if (value > l) break;
                
//                 if (l % value == 0) {
//                     possible_ks.insert(l / value);
//                 }
//             }
//         }
        
//         cout << possible_ks.size() << endl;
//     }
    
//     return 0;
// }