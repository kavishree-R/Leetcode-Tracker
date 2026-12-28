// Last updated: 12/28/2026, 12:00:03 PM
1class Solution {
2    public int arraySign(int[] nums) {
3        int count=0;
4        for(int i=0;i<nums.length;i++){
5            if(nums[i]==0)
6            return 0;
7            if(nums[i]<0)
8            count++;
9        }
10            if(count%2==0)
11            return 1;
12            else return -1;
13
14        
15    }
16}