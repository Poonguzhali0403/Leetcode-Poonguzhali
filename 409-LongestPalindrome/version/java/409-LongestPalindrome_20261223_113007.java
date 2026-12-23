// Last updated: 12/23/2026, 11:30:07 AM
1class Solution {
2    public int longestPalindrome(String s) {
3        int freq[]=new int[128];
4        for(int i=0;i<s.length();i++){
5        freq[s.charAt(i)]++;
6        }
7        int ans=0;
8        for(int i=0;i<128;i++){
9            ans+=(freq[i]/2)*2;
10        }
11        if(ans<s.length()){
12            ans+=1;
13
14        }
15        return ans;
16
17    
18    }
19}