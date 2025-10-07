//Given an array of nums of n integers. Every integer in the array appears twice except one integer. Find the number that appeared once in the array.

public class Easy13 {
    public int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }

    public static void main(String[] args) {
        Easy13 sol = new Easy13();
        int[] nums = {4, 1, 2, 4, 2};
        int result = sol.singleNumber(nums);
        System.out.println("The single number is: " + result);
    }
}
