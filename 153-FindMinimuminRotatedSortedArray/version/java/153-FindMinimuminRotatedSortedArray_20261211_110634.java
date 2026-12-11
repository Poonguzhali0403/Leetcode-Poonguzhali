// Last updated: 12/11/2026, 11:06:34 AM
1class Solution {
2    public int findMin(int[] nums) {
3
4        int min = nums[0];
5
6        for(int i = 1; i < nums.length; i++) {
7            if(nums[i] < min) {
8                min = nums[i];
9            }
10        }
11
12        return min;
13    }
14}
15