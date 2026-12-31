public class MaxSubarraySum {

    // Brute Force Approach
    // Time Complexity: O(n^3)
    // Space Complexity: O(1)
    public static int maxSubArray(int[] nums) {

        int maxSum = Integer.MIN_VALUE;

        for (int start = 0; start < nums.length; start++) {

            for (int end = start; end < nums.length; end++) {

                int currentSum = 0;

                for (int i = start; i <= end; i++) {
                    currentSum += nums[i];
                }

                maxSum = Math.max(maxSum, currentSum);
            }
        }

        return maxSum;
    }


    public static void main(String[] args) {

        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int answer = maxSubArray(nums);

        System.out.println("Maximum Subarray Sum: " + answer);
    }
}
