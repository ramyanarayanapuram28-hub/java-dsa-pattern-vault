import java.util.Arrays;

/**
 * Problem: Coin Change
 * Pattern: Dynamic Programming (1D Bottom-Up Tabulation)
 * Time Complexity: O(amount * coins.length) — outer loop over amounts, inner loop over coins
 * Space Complexity: O(amount) — 1D dp array storing minimum coins for each amount
 */
public class CoinChange {

    public int coinChange(int[] coins, int amount) {
        if (amount == 0) {
            return 0;
        }

        int unreachable = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, unreachable);
        dp[0] = 0;

        for (int currentAmount = 1; currentAmount <= amount; currentAmount++) {
            for (int coin : coins) {
                if (coin <= currentAmount && dp[currentAmount - coin] != unreachable) {
                    dp[currentAmount] = Math.min(dp[currentAmount], dp[currentAmount - coin] + 1);
                }
            }
        }

        return dp[amount] == unreachable ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        CoinChange solver = new CoinChange();
        System.out.println(solver.coinChange(new int[]{1, 2, 5}, 11)); // 3
        System.out.println(solver.coinChange(new int[]{2}, 3));       // -1
        System.out.println(solver.coinChange(new int[]{1}, 0));       // 0
    }
}