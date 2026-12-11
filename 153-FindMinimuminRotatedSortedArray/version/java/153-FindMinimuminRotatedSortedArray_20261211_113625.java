// Last updated: 12/11/2026, 11:36:25 AM
1class Solution {
2    public int findMin(int[] nums) {
3        int min= nums[0];
4        for(int i=0;i<nums.length;i++){
5        if(nums[i]<min)
6           min=nums[i];
7
8        
9    }
10    return min;
11    }
12}