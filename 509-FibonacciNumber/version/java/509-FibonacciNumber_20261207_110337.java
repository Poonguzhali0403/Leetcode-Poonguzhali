// Last updated: 12/7/2026, 11:03:37 AM
1class Solution {
2    public int fib(int n) {
3         int n1=0,n2=1,n3=0;
4         if(n==0)
5         return 0;
6         if(n==1)
7         return 1;
8         for(int i=2;i<=n;i++){
9            n3=n1+n2;
10            n1=n2;
11            n2=n3;
12            
13         }
14         return n3;
15        
16    }
17}