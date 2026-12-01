public class _1004_MaxConsecutiveOnesIII {

    public static int longestOne(int[] nums, int k) {
        int left = 0;
        int zero_count = 0;

        for (int right = 0; right <= nums.length - 1; right++) {
            if (nums[right] == 0) {
                zero_count++;
            }

            if (zero_count > k) {
                if (nums[left] == 0) {
                    zero_count--;
                }

                left++;
            }
        }
        return nums.length - left;
    }

    public static void main(String[] args) {
        int[] nums = {};
        int k = 0;

        int result = longestOne(nums, k);
        System.out.println(result);
    }
}
