class Solution {

    int findMin(int[] nums) {

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return nums[left];
    }
}

public class step {

    public static void main(String[] args) {

        int[] nums = {3, 4, 5, 1, 2};

        Solution s = new Solution();

        System.out.println(s.findMin(nums));
    }
}