// Last updated: 12/9/2026, 10:02:27 AM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3
4        int count = 0;
5        int max = 0;
6
7        for(int i = 0; i < nums.length; i++) {
8
9            if(nums[i] == 1) {
10                count++;
11            }
12            else {
13                count = 0;
14            }
15
16            if(count > max) {
17                max =  count;
18            }
19        }
20
21        return max;
22    }
23}