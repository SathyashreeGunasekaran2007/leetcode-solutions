class Solution {
    public int search(int[] nums, int target) {
        int left = 0; 
        int right = nums.length - 1;
        while(left <= right){
            int mid = left + (right - left)/2;
            if(nums[mid] == target){
                return mid;
            }else if(nums[left] <= nums[mid]){//CHECK whether left is sorted
                if(target >= nums[left] && target < nums[mid]){//Check whether the target is in the left side
                    right = mid - 1;
                }else{//the target is in the right side
                    left = mid + 1;
                }
            }else{//The right is sorted then the target is in the right
                if(target > nums[mid] && target <= nums[right]){
                    left = mid + 1;
                }else{
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
}