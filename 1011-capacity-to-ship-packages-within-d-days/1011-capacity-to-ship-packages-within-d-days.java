class Solution {
    boolean isPossible(int[] weights, int days, int capacity){
        int day = 1;//Day starts with 1
        int wt = 0;//weights in the boat is initialized to 0
        for(int product : weights){
            if(product + wt <= capacity){//if the next weights is less than the boat capacity then add the product
                wt += product;
            }else{//if is not less than the boats capacity go to next day and send only that product
                day++;
                wt = product;
            }
        }
        return day <= days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int max = weights[0];
        int sum = 0;
        for(int i = 0; i < weights.length; i++){
            if(weights[i] > max){
                max = weights[i];
            }
        }
        int left = max;
        for(int i = 0; i < weights.length; i++){
            sum += weights[i];
        }
        int right = sum;
        int res = 0;
        while(left <= right){
            int mid = left + (right - left) / 2;
            if(isPossible(weights,days,mid)){//Find the capacity check whether there is smallest capacity so move right
                res = mid;
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return left;
    }
}