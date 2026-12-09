// Last updated: 12/9/2026, 11:45:30 AM
1class Solution {
2    public int missingNumber(int[] nums) {
3        int n=nums.length;
4        int sum=0;
5        for(int i=0;i<nums.length;i++){
6            sum+=nums[i];
7        }
8         int total=n*(n+1)/2;
9        return total-sum;
10        
11    }
12}