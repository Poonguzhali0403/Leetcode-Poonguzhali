// Last updated: 12/9/2026, 2:16:31 PM
1class Solution {
2    public void merge(int[] nums1, int n, int[] nums2, int m) {
3        int i= n-1;
4        int j=m-1;
5        int k=n+m-1;
6        while(i>=0&&j>=0){
7            if(nums1[i]>nums2[j]){
8            nums1[k--]=nums1[i--];
9            }
10
11        
12        else{
13            nums1[k--]=nums2[j--];
14        }
15        }
16        while(j>=0){
17            nums1[k--]=nums2[j--];
18        }
19        
20        
21    }
22}