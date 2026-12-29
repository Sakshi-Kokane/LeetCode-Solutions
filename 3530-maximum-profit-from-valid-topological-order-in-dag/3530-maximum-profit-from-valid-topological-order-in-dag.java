
import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        // Step 1: Store prerequisites
        int[] prerequisites = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prerequisites[v] |= (1 << u);
        }

        // Step 2: Initialize DP
        int totalMasks = 1 << n;

        int[] dp = new int[totalMasks];
        Arrays.fill(dp, Integer.MIN_VALUE);

        dp[0] = 0;

        // Step 3: Bitmask DP
        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }

            // Calculate next position
            int position = Integer.bitCount(mask) + 1;

            for (int node = 0; node < n; node++) {

                // Skip already processed nodes
                if ((mask & (1 << node)) != 0) {
                    continue;
                }

                // Check if all prerequisites are processed
                if ((mask & prerequisites[node]) == prerequisites[node]) {

                    int newMask = mask | (1 << node);

                    int newProfit = dp[mask] + score[node] * position;

                    dp[newMask] = Math.max(dp[newMask], newProfit);
                }
            }
        }

        // Step 4: Return maximum profit
        return dp[totalMasks - 1];
    }
}
