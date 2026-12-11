class Solution {
    
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = getPrefixArray(nums);
        int[] sufix = getSufixArray(nums);

        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            result[i] = prefix[i] * sufix[i];
        }
        return result;
    }

    private int[] getPrefixArray(int[] nums) {
        int[] prefix = new int[nums.length];
        int product = 1;
        for (int i = 0; i < nums.length; i++) {
            prefix[i] = product;
            product *= nums[i];
        }
        return prefix;
    }

    private int[] getSufixArray(int[] nums) {
        int[] sufix = new int[nums.length];
        int product = 1;
        for (int i = nums.length-1; i >= 0; i--) {
            sufix[i] = product;
            product *= nums[i];
        }
        return sufix;
    }
    
}  
