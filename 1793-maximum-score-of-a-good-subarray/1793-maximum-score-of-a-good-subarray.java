//
// class Solution {
//     public int maximumScore(int[] nums, int k) {
//         return solve(nums, 0, k, k, Integer.MAX_VALUE);
//     }

//     public int solve(int[] nums, int i, int j,
//                      int k, int minElement) {

//         if (i > k) {
//             return Integer.MIN_VALUE;
//         }

//         if (j == nums.length) {
//             return solve(nums, i + 1, k, k, Integer.MAX_VALUE);
//         }

//         if (j == k) {
//             for (int x = i; x <= k; x++) {
//                 minElement = Math.min(minElement, nums[x]);
//             }
//         } else {
//             minElement = Math.min(minElement, nums[j]);
//         }

//         int score = minElement * (j - i + 1);

//         int next = solve(nums, i, j + 1, k, minElement);

//         return Math.max(score, next);
//     }
// }

//greedy +2 pointer approach
class Solution {
    public int maximumScore(int[] nums, int k) {

        int left = k;
        int right = k;

        int minElement = nums[k];
        int maxScore = minElement;

        while (left > 0 || right < nums.length - 1) {

            if (left == 0) {
                right++;
            }
            else if (right == nums.length - 1) {
                left--;
            }
            else if (nums[left - 1] > nums[right + 1]) {
                left--;
            }
            else {
                right++;
            }

            minElement = Math.min(minElement,
                                  Math.min(nums[left], nums[right]));

            int length = right - left + 1;

            maxScore = Math.max(maxScore,
                                minElement * length);
        }

        return maxScore;
    }
}