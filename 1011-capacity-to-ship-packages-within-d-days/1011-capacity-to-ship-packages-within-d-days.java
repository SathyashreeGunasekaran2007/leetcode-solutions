class Solution {
    boolean isPossible(int[] weights,int days, int capacity){
        int day = 1;
        int wt = 0;
        for(int product : weights){
            if(product + wt <= capacity){
                wt += product;
            }else{
                day++;
                wt = product;
            }
        }
        return day <= days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int max = weights[0];
        int sum = 0;
        for(int weight : weights){
            max = Math.max(max,weight);
            sum += weight;
        }
        int left = max;
        int right = sum;
        while(left <= right){
            int mid = left + (right - left) / 2;
            if(isPossible(weights,days,mid)){
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return left;
    }
}