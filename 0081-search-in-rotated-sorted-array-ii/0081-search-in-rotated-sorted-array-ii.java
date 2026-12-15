class Solution {
    public boolean search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while(left <= right){
            int mid = left + (right - left) / 2;
            if(nums[mid] == target){//If mid is the target return index                 
                return true;
            }
            if(nums[left] == nums[mid] && nums[mid] == nums[right]){//If the left and right are same then it has duplicates so continue
                left++;
                right--;
                continue;
            }else if(nums[left] <= nums[mid]){//check whether the left is sorted
                if(target>= nums[left] && target <= nums[mid]){//check whether the target is in the left
                    right = mid - 1;
                }else{
                    left = mid + 1;
                }
            }else{//then the right is sorted
                if(target >= nums[mid] && target <= nums[right]){//check whether the target is in the right
                    left = mid + 1;
                }else{
                    right = mid - 1;
                }
            }
        }
        return false;
    }
}