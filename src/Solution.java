public class Solution {

    public int findMin(int[] nums) {
        /**
         * initializing variables
         */
        int left = 0;
        int right = nums.length - 1;
        int ans = nums[0];

        /**
         * Checking edge case of the array having only one element
         */
        if (nums.length == 1) {
            return ans;
        }
        /**
         * runs a while loop till left<=right
         */
        while (left <= right) {
            /**
             * Check ifthe current left and right position makes the array completely sorted
             * or not?
             */
            if (nums[left] < nums[right]) {
                /**
                 * Update the answer accordingly
                 */
                ans = Math.min(ans, nums[left]);
            }
            /**
             * We update our middle pointer
             */
            int mid = (left + right) / 2;
            /**
             * Update answer if mid is less than ans
             */
            ans = Math.min(ans, nums[mid]);
            /**
             * Update left pointer if the left is less than mid.
             * Correspondingly also update right pointer in else condition.
             */
            if (nums[left] <= nums[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

}
