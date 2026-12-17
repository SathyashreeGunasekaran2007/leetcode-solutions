class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;//the minimum is 1 as the maximum hour is 1 for 11 bananas
        int max = 0;
        for(int i = 0; i < piles.length; i++){
            max = Math.max(max,piles[i]);
        }
        int right = max;//the right is maximum no of piles as the monkey can complete 
        while(left <= right){
            int mid = left + (right - left) / 2;
            long hours = 0;
            for(int pile : piles){
                hours += (pile + mid - 1)/mid;
            }
            if(hours <= h){//If you found the highest hours of eating banana find the lowest as they are asking for this minimum
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return left;
    }
}