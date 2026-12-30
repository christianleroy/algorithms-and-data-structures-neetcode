class Solution:
    def coinChange(self, coins: List[int], amount: int) -> int:
        INF = float("inf")
        dp = [INF] * (amount+1)
        dp[0] = 0
        for i in range(amount+1):
            for j in coins:
                if j <= i:
                    rem = i-j
                    dp[i] = min(dp[i], 1 + dp[rem])
        return dp[amount] if dp[amount] <= amount else -1