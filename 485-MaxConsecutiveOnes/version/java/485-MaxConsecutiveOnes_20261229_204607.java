// Last updated: 12/29/2026, 8:46:07 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3
4        int count = 0;
5        int max_count = 0;
6
7        for (int i = 0; i < nums.length; i++) {
8            if (nums[i] == 0) {
9                max_count = Math.max(max_count, count);
10                count = 0;
11            } else {
12                count++;
13            }
14        }
15
16        return max_count > count ? max_count : count;
17    }
18}