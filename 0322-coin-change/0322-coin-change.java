class Solution {
    public int solve(int[] coins, int amount,int[] memo) {
        
        if (amount < 0)
            return -1;
        if (amount == 0)
            return 0;
        if(memo[amount]!=-2) return memo[amount]; 

        int best = Integer.MAX_VALUE;

        for (int i = 0; i < coins.length; i++) {
            int temp = solve(coins, amount - coins[i],memo);

            if (temp != -1) {
                best = Math.min(1 + temp, best);
            }
        }

        return memo[amount]=best == Integer.MAX_VALUE ? -1 : best;
    }

    public int coinChange(int[] coins, int amount) {
        int[] memo=new int[amount+1];
        Arrays.fill(memo,-2);
        return solve(coins, amount,memo);
    }
}
