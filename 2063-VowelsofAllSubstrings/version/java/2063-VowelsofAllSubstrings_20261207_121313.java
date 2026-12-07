// Last updated: 12/7/2026, 12:13:13 PM
1class Solution {
2    public long countVowels(String word) {
3        long count=0;
4        int n=word.length();
5        for(int i=0;i<n;i++){
6        char ch=word.charAt(i);
7        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
8        count+=(long)(i+1)*(n-i);
9        }
10        }
11        return count;
12    }
13}