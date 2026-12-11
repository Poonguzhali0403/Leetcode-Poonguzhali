// Last updated: 12/11/2026, 9:38:54 AM
1class Solution {
2    public void rotate(int[] nums, int k) {
3       int n=nums.length; 
4        k=k%n;
5        reverse(nums,0,n-1);
6         reverse(nums,0,k-1);
7          reverse(nums,k,n-1);
8    }
9    private void reverse(int[] nums,int l,int r) {
10            while(l<r){
11                int temp=nums[l];
12                nums[l]=nums[r];
13                nums[r]=temp;
14                l++;
15                r--;
16            }
17
18        
19    }
20}
21