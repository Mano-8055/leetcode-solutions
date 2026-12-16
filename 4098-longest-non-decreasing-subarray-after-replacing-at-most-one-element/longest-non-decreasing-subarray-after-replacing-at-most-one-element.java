class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n; // Any array of length 1 or 2 can be made non-decreasing in at most 1 change
        }

        int[] left = new int[n];
        int[] right = new int[n];

        // 1. Longest non-decreasing subarray ending at i
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = (nums[i - 1] <= nums[i]) ? left[i - 1] + 1 : 1;
        }

        // 2. Longest non-decreasing subarray starting at i
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = (nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;
        }

        // Initialize with replacing index 0 or index n - 1
        int maxLen = Math.max(1 + right[1], left[n - 2] + 1);

        // 3. Evaluate replacing each middle element nums[i]
        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                // Valid bridge: merge left run, replaced element, and right run
                maxLen = Math.max(maxLen, left[i - 1] + 1 + right[i + 1]);
            } else {
                // Cannot bridge: extend either the left run or the right run by 1
                maxLen = Math.max(maxLen, Math.max(left[i - 1] + 1, 1 + right[i + 1]));
            }
        }

        return maxLen;
    }
}