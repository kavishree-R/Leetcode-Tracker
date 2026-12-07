// Last updated: 12/7/2026, 12:31:42 PM
1class Solution {
2    public int[] dailyTemperatures(int[] temperatures) {
3        int n=temperatures.length;
4        int[] ans=new int[n];
5        Stack<Integer> stack=new Stack<>();
6        for(int i=0;i<n;i++){
7            while(!stack.isEmpty()&& temperatures[i]>temperatures[stack.peek()]){
8                int prevIndex=stack.pop();
9                ans[prevIndex]=i-prevIndex;
10            }
11            stack.push(i);
12        }
13        return ans;
14    }
15}