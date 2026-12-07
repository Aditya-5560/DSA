class Solution {
    public int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }
        
        int twoStepsBack = 1; // Ways to reach step 1
        int oneStepBack = 2;  // Ways to reach step 2
        
        for (int i = 3; i <= n; i++) {
            int current = oneStepBack + twoStepsBack;
            twoStepsBack = oneStepBack;
            oneStepBack = current;
        }
        
        return oneStepBack;
    }
}
