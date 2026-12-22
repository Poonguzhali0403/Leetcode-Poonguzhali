// Last updated: 12/22/2026, 4:00:10 PM
1class Solution {
2    public int lengthOfLongestSubstring(String s) {
3
4        int max = 0;
5
6        for (int i = 0; i < s.length(); i++) {
7
8            boolean[] seen = new boolean[65536];
9
10            for (int j = i; j < s.length(); j++) {
11
12                char ch = s.charAt(j);
13
14                if (seen[ch]) {
15                    break;
16                }
17
18                seen[ch] = true;
19
20                max = Math.max(max, j - i + 1);
21            }
22        }
23
24        return max;
25    }
26}