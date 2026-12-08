// Last updated: 12/8/2026, 1:54:10 PM
1
2class Solution {
3    public void moveZeroes(int[] nums) {
4
5        int j = 0;
6
7        for (int i = 0; i < nums.length; i++) {
8
9            if (nums[i] != 0) {
10
11                int temp = nums[i];
12                nums[i] = nums[j];
13                nums[j] = temp;
14
15                j++;
16            }
17        }
18    }
19}
20