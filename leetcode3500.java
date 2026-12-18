class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] pf1 = new long[n];
        long[] pf2 = new long[n];

        pf1[0] = nums[0];
        pf2[0] = cost[0];
        for (int i = 1; i < n; i++) {
            pf1[i] = pf1[i - 1] + nums[i];
            pf2[i] = pf2[i - 1] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[n] = 0; 

        for (int l = n - 1; l >= 0; l--) {

            long pCost  = (l > 0) ? pf2[l - 1] : 0;
            long rem = pf2[n - 1] - pCost;

            long best = Long.MAX_VALUE;
            for (int r = l; r < n; r++) {
                long subCostSum = pf2[r] - pCost;

                long currentCost = pf1[r] * subCostSum + k * rem;

                best = Math.min(best, currentCost + dp[r + 1]);
            }
            dp[l] = best;
        }

        return dp[0]; 
    }
}