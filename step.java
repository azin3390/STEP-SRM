class Solution {

    int[] productExceptSelf(int[] nums) {

        int[] answer = new int[nums.length];

        int product = 1;

        for (int i = 0; i < nums.length; i++) {
            answer[i] = product;
            product = product * nums[i];
        }

        product = 1;

        for (int i = nums.length - 1; i >= 0; i--) {
            answer[i] = answer[i] * product;
            product = product * nums[i];
        }

        return answer;
    }
}

public class step {

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 4};

        Solution s = new Solution();

        int[] result = s.productExceptSelf(nums);

        System.out.print("[");

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);

            if (i < result.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}