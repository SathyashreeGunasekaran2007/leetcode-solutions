class Solution {
    public int climbStairs(int n) {//Greedy
        if(n == 1){
            return n;
        }
        if(n == 2){
            return n;
        }
        int twosteps = 1;//twostep before 3 is 1
        int onesteps = 2;//onestep before 3 is 2
        for(int i = 3; i <= n; i++){
            int current = twosteps + onesteps;
            twosteps = onesteps; //for the next the second step will be the before steps first step 
            onesteps = current;//for the next the current step will be the onestep to reach the destination
        }
        return onesteps;   
    }
}