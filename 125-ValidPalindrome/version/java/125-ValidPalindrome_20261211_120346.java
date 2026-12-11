// Last updated: 12/11/2026, 12:03:46 PM
1class Solution {
2    public boolean isPalindrome(String s) {
3
4        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");
5
6        int left = 0;
7        int right = s.length() - 1;
8
9        while(left < right) {
10
11            if(s.charAt(left) != s.charAt(right)) {
12                return false;
13            }
14
15            left++;
16            right--;
17        }
18
19        return true;
20    }
21}