// Last updated: 12/28/2026, 3:15:57 PM
1class Solution {
2    public int maxProduct(int[] nums) {
3        int max1 = 0;
4        int max2 = 0;
5
6    for (int i = 0; i < nums.length; i++) {
7
8        if (nums[i] > max1) {
9            max2 = max1;
10            max1 = nums[i];
11        }
12        else if (nums[i] > max2) {
13            max2 = nums[i];
14        }
15    }
16
17    return (max1 - 1) * (max2 - 1);
18
19    }
20}