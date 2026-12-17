class Solution {
    public int maxProduct(int[] nums) {
        int leftpro = 1;
        int rightpro = 1;
        int max = nums[0];
        for(int i = 0; i < nums.length; i++){
            leftpro = leftpro == 0 ? 1 : leftpro;
            rightpro = rightpro == 0 ? 1 : rightpro;
            leftpro *= nums[i];
            rightpro *= nums[nums.length-1-i];
            max = Math.max(max,Math.max(leftpro,rightpro));
        }
        return max;
    }
}