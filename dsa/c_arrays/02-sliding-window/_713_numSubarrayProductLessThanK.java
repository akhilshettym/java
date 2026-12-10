public class _713_numSubarrayProductLessThanK {

    public static int numSubarrayProductLessThanK(int[] nums, int k) {
        int left = 0;
        int count = 0;
        int product = 1;

        for (int right = 0; right < nums.length; right++) {
            if (k <= 1)
                return 0;

            product *= nums[right];

            while (product >= k) {
                product /= nums[left];
                left++;
            }
            count += right - left + 1;
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = { 10, 2, 5, 6 };
        int k = 100;

        int result = numSubarrayProductLessThanK(nums, k);
        System.out.println(result);
    }
}