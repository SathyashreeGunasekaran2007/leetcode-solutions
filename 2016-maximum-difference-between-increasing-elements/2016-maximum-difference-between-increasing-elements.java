class Solution {
    public int maximumDifference(int[] nums) {
        int max = -1;
        int sub = 0;
        for(int j = 0; j < nums.length;j++){
            for(int i = j + 1; i < nums.length; i++){
                if(nums[i] > nums[j]){
                    sub = nums[i] - nums[j];
                    if(sub > max){
                        max = sub;
                    }
                }
            }
        }
        return max;
    }
}