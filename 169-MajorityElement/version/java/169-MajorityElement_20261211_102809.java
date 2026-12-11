// Last updated: 12/11/2026, 10:28:09 AM
1class Solution {
2    public int majorityElement(int[] nums) {
3
4        int candidate = 0;
5        int count = 0;
6
7        for (int i = 0; i < nums.length; i++) {
8
9            if (count == 0) {
10                candidate = nums[i];
11            }
12
13            if (nums[i] == candidate) {
14                count++;
15            } else {
16                count--;
17            }
18        }
19
20        return candidate;
21    }
22}