// Last updated: 12/10/2026, 11:46:06 AM
1class Solution {
2    public int searchInsert(int[] nums, int target) {
3        for(int i=0;i<nums.length;i++){
4            if(nums[i]>= target)
5            return i;
6        }
7        return nums.length;
8        
9    }
10}