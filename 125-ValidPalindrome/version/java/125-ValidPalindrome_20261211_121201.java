// Last updated: 12/11/2026, 12:12:01 PM
1class Solution {
2    public boolean isPalindrome(String s) {
3
4        s= s.toLowerCase().replaceAll("[^a-z0-9]", "");
5        int l=0;
6        int r=s.length()-1;
7        while(l<r){
8            if(s.charAt(l)!=s.charAt(r)){
9                return false;
10            }
11            l++;
12            r--;
13
14        }
15        return true;
16    }
17}