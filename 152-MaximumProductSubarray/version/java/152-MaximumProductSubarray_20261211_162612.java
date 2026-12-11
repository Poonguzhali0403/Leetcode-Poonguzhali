// Last updated: 12/11/2026, 4:26:12 PM
1class Solution {
2    public int maxProduct(int[] nums) {
3        int max=nums[0];
4        for(int i=0;i<nums.length;i++){
5            int product=1;
6        
7        for(int j=i;j<nums.length;j++){
8            product*=nums[j];
9        
10        if(product>max){
11            max=product;
12        }
13        }}
14        return max;
15    }
16    
17}