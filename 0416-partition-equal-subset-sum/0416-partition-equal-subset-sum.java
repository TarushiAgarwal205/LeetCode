// class Solution {
//     public boolean canPartition(int[] nums) {

//         int sum = 0;

//         for (int i = 0; i < nums.length; i++) {
//             sum += nums[i];
//         }

//         if (sum % 2 != 0) {
//             return false;
//         }

//         int target = sum / 2;

//         return solve(nums, 0, target);
//     }

//     public boolean solve(int[] nums, int idx, int target) {

//         // Target achieved
//         if (target == 0) {
//             return true;
//         }

//         // No elements left
//         if (idx == nums.length) {
//             return false;
//         }

//         // Include current element
//         boolean include = false;

//         if (nums[idx] <= target) {
//             include = solve(nums, idx + 1, target - nums[idx]);
//         }

//         // Exclude current element
//         boolean exclude = solve(nums, idx + 1, target);

//         return include || exclude;
//     }
// }

class Solution {
    public boolean canPartition(int[] nums) {

        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        if (sum % 2 != 0) {
            return false;
        }

        int target = sum / 2;

        int[][] dp = new int[nums.length][target + 1];

        for (int i = 0; i < nums.length; i++) {
            Arrays.fill(dp[i], -1);
        }

        return solve(nums, 0, target, dp);
    }

    public boolean solve(int[] nums, int idx, int target, int[][] dp) {

        if (target == 0) {
            return true;
        }

        if (idx == nums.length) {
            return false;
        }

        // Already calculated?
        if (dp[idx][target] != -1) {
            return dp[idx][target] == 1;
        }

        // Include
        boolean include = false;

        if (nums[idx] <= target) {
            include = solve(nums, idx + 1, target - nums[idx], dp);
        }

        // Exclude
        boolean exclude = solve(nums, idx + 1, target, dp);

        boolean ans = include || exclude;

        dp[idx][target] = ans ? 1 : 0;

        return ans;
    }
}
