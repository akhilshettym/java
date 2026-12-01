public class _485_findMaxConsecutiveOnes {

    public static int findMaxConsecutiveOnes(int[] nums) {
        int curr_count = 0;
        int max_count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                curr_count++;
            } else {
                max_count = Math.max(max_count, curr_count);
                curr_count = 0;
            }
        }
        return Math.max(max_count, curr_count);
    }

    public static void main(String[] args) {
        int nums[] = { 1, 1, 1, 0, 1, 1, 1, 1 };

        int result = findMaxConsecutiveOnes(nums);
        System.out.println(result);
    }
}
