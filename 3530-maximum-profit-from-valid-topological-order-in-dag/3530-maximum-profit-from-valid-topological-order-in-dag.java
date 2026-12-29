import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        // Store prerequisites using bitmask
        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        int size = 1 << n;

        // DP array
        int[] dp = new int[size];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Current position
            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Check whether node i is already processed
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are processed
                if ((mask & pre[i]) == pre[i]) {

                    int newMask = mask | (1 << i);

                    int profit = dp[mask] + score[i] * position;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return dp[size - 1];
    }
}