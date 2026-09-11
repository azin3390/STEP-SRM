class Solution {

    boolean containsDuplicate(int[] nums) {

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {

                if (nums[i] == nums[j]) {
                    return true;
                }
            }
        }

        return false;
    }
}

public class step {

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 1};

        Solution s = new Solution();

        System.out.println(s.containsDuplicate(nums));
    }
}