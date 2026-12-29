// Last updated: 12/29/2026, 8:43:41 PM
1class Solution {
2    public int maxProfit(int[] prices) {
3        int minprice=prices[0];
4        int maxprofit=0;
5        for(int i=0;i<prices.length;i++){
6            if(prices[i] < minprice){
7                minprice =prices[i];
8            }else{
9                int profit=prices[i]-minprice;
10            
11            if(profit > maxprofit){
12                maxprofit=profit;
13            }
14        }
15        }
16        return maxprofit;
17    }
18}