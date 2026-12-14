class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] Leftpro = new int[nums.length];
        int[] Rightpro = new int[nums.length];
        int[] res = new int[nums.length];
        Leftpro[0] = 1;
        for(int i=1; i < nums.length; i++){
            Leftpro[i] = Leftpro[i-1] * nums[i-1];
        }
        Rightpro[nums.length-1] = 1;
        for(int j = nums.length-2; j>= 0; j--){
            Rightpro[j] = Rightpro[j+1] * nums[j+1]; 
        }
        for(int i = 0; i < nums.length; i++){
            res[i] = Leftpro[i] * Rightpro[i];
        }
        return res;
    }
}