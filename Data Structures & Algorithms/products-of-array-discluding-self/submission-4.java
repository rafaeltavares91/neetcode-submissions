class Solution {
    
    public int[] productExceptSelf(int[] nums) {
        int[] result = getSufixArray(nums);
        int product = 1;
        for (int i = 0; i < nums.length; i++) {
            result[i] *= product;
            product *= nums[i];
        }
        return result;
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
