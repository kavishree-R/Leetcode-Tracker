// Last updated: 12/29/2026, 8:49:51 PM
1import java.util.*;
2
3class Solution {
4    public List<List<Integer>> threeSum(int[] nums) {
5        Arrays.sort(nums);
6        Set<List<Integer>> set = new HashSet<>();
7        int n = nums.length;
8
9        for (int i = 0; i < n - 2; i++) {
10            for (int j = i + 1; j < n - 1; j++) {
11
12                int x = -(nums[i] + nums[j]);
13
14                if (Arrays.binarySearch(nums, j + 1, n, x) >= 0) {
15                    set.add(Arrays.asList(nums[i], nums[j], x));
16                }
17            }
18        }
19
20        return new ArrayList<>(set);
21    }
22}