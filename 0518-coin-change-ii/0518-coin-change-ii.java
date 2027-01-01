
class Solution {

    public int solve(int[] coins, int amount, int i, int[][] memo) {

        // Base cases
        if (amount == 0)
            return 1;

        if (i == coins.length)
            return 0;

        if (memo[i][amount] != -1)
            return memo[i][amount];

        int take = 0;

        // Take the current coin
        if (coins[i] <= amount) {
            take = solve(coins, amount - coins[i], i, memo);
        }

        // Do not take the current coin
        int notTake = solve(coins, amount, i + 1, memo);

        return memo[i][amount] = take + notTake;
    }

    public int change(int amount, int[] coins) {

        int[][] memo = new int[coins.length][amount + 1];

        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        return solve(coins, amount, 0, memo);
    }
}
