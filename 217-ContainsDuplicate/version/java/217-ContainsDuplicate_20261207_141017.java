// Last updated: 12/7/2026, 2:10:17 PM
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3     Arrays.sort(nums);
4     for(int i=1;i<nums.length;i++){
5     if(nums[i]==nums[i-1])
6      return true;
7}
8return false;
9    }
10}