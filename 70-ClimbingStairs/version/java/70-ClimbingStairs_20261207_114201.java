// Last updated: 12/7/2026, 11:42:01 AM
1class Solution {
2    public int climbStairs(int n) {
3        if(n<=3) return n;
4        int p1=2;
5        int p2=3;
6        int c=0;
7        for(int i=3;i<n;i++){
8             c=p1+p2;
9             p1=p2;
10             p2=c;
11            
12        }
13        return c;
14        
15    }
16}