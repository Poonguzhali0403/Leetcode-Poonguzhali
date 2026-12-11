// Last updated: 12/11/2026, 12:18:47 PM
1import java.util.*;
2
3class Solution {
4    public boolean isAnagram(String s, String t) {
5        if(s.length()!=t.length()){
6            return false;
7        }
8        char[]a=s.toCharArray();
9        char[]b=t.toCharArray();
10        Arrays.sort(a);
11        Arrays.sort(b);
12
13        return  Arrays.equals(a,b);
14    }
15}
16