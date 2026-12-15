class NumArray {
    int runningTotal[];
    public NumArray(int[] nums) {
        runningTotal = new int[nums.length];
        runningTotal[0] = nums[0];//keep the first number as the same
        for(int i = 1; i < nums.length; i++){//Calculate the running total
            runningTotal[i] = runningTotal[i-1] + nums[i];
        }
    }
    
    public int sumRange(int left, int right) {
        if(left == 0){//If the left is 0th index we cannot minus the before index so return left
            return runningTotal[right];
        }
        return runningTotal[right] - runningTotal[left - 1];//if we want to print 2-5 then minus only the first index that is left - 1
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */