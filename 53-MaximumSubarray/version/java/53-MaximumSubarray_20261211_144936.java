// Last updated: 12/11/2026, 2:49:36 PM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int maxsum=nums[0];
4        int currsum=nums[0];
5        for(int i=1;i<nums.length;i++){
6            currsum= Math.max(nums[i],currsum+nums[i]);
7            maxsum=Math.max(currsum,maxsum);
8        }
9        return maxsum;
10        
11    }
12}