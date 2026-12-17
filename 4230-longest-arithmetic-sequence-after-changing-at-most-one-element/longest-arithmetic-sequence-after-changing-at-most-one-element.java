class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) {
            return n; // Any array of length <= 3 can be made arithmetic in at most 1 change
        }

        int[] left = new int[n];
        int[] right = new int[n];

        // 1. Longest arithmetic subarray ending at i
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // 2. Longest arithmetic subarray starting at i
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        // Boundary choices: replace index 0 or index n - 1
        int maxLen = Math.max(1 + right[1], left[n - 2] + 1);

        // 3. Evaluate replacing each middle element nums[i]
        for (int i = 1; i < n - 1; i++) {
            // Option A: Simply extend left run or right run by 1
            maxLen = Math.max(maxLen, Math.max(left[i - 1] + 1, 1 + right[i + 1]));

            // Option B: Try bridging nums[i - 1] and nums[i + 1] with a valid integer midpoint
            long gap = (long) nums[i + 1] - nums[i - 1];
            if (gap % 2 == 0) {
                long d = gap / 2;

                boolean matchLeft = (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d);
                boolean matchRight = (i <= n - 3 && (long) nums[i + 2] - nums[i + 1] == d);

                if (matchLeft && matchRight) {
                    maxLen = Math.max(maxLen, left[i - 1] + 1 + right[i + 1]);
                } else if (matchLeft) {
                    maxLen = Math.max(maxLen, left[i - 1] + 2); // left run + nums[i] + nums[i + 1]
                } else if (matchRight) {
                    maxLen = Math.max(maxLen, right[i + 1] + 2); // nums[i - 1] + nums[i] + right run
                }
            }
        }

        return maxLen;
    }
}