class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                // The drop is to the right of mid, so mid can't be the minimum
                left = mid + 1;
            } else {
                // mid..right is sorted, so the minimum is mid or to its left
                right = mid;
            }
        }

        return nums[left];
    }
}