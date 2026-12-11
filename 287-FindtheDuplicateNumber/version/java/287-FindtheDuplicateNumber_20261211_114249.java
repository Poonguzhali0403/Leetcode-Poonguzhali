// Last updated: 12/11/2026, 11:42:49 AM
1class Solution {
2    public int findDuplicate(int[] nums) {
3
4        Arrays.sort(nums);
5
6        for(int i = 1; i < nums.length; i++) {
7            if(nums[i] == nums[i - 1]) {
8                return nums[i];
9            }
10        }
11
12        return -1;
13    }
14}