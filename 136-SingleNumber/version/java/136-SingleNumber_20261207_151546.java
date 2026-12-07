// Last updated: 12/7/2026, 3:15:46 PM
1class Solution {
2    public int singleNumber(int[] nums) {
3        int r=0;
4        for(int i=0;i<nums.length;i++){
5        r=r^nums[i];
6    }
7        return r;
8}
9}