// Last updated: 12/29/2026, 10:34:32 AM
1class Solution {
2    public int[] plusOne(int[] digits) {
3    for (int i = digits.length-1; i >=0; i--) {
4        if (digits[i] != 9) {
5            digits[i]++;
6            break;
7        } else {
8            digits[i] = 0;
9        }
10    }
11    if (digits[0] == 0) {
12        int[] res = new int[digits.length+1];
13        res[0] = 1;
14        return res;
15    }
16    return digits;
17}
18   
19}