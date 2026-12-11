// Last updated: 12/11/2026, 11:30:25 AM
1class Solution {
2    public int search(int[] nums, int target) {
3
4        int left = 0, right = nums.length - 1;
5
6        while (left <= right) {
7
8            int mid = left + (right - left) / 2;
9
10            if (nums[mid] == target) {
11                return mid;
12            }
13
14            // Left half is sorted
15            if (nums[left] <= nums[mid]) {
16
17                if (target >= nums[left] && target < nums[mid]) {
18                    right = mid - 1;
19                } else {
20                    left = mid + 1;
21                }
22
23            } 
24            // Right half is sorted
25            else {
26
27                if (target > nums[mid] && target <= nums[right]) {
28                    left = mid + 1;
29                } else {
30                    right = mid - 1;
31                }
32            }
33        }
34
35        return -1;
36    }
37}