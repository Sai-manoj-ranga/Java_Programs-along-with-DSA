package com.leetCodePrograms;
import java.util.*;
public class StoneGame {
    private int[][] dp;
    private int[] suffix;
    private int n;

    public int stoneGameII(int[] piles) {

        n = piles.length;

        // suffix[i] = sum of piles from i to n-1
        suffix = new int[n + 1];

        // Build suffix sum
        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + piles[i];
        }

        // DP table
        dp = new int[n][n + 1];

        // -1 means state is not calculated yet
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        // Alice starts from index 0 with M = 1
        return solve(0, 1);
    }

    private int solve(int i, int M) {

        // If current player can take all remaining piles
        if (i + 2 * M >= n) {
            return suffix[i];
        }

        // If already calculated
        if (dp[i][M] != -1) {
            return dp[i][M];
        }

        int best = 0;

        // Try taking X piles
        for (int X = 1; X <= 2 * M; X++) {

            // Update M
            int nextM = Math.max(M, X);

            // Current player's maximum stones
            int currentStones =
                    suffix[i] - solve(i + X, nextM);

            // Choose the best option
            best = Math.max(best, currentStones);
        }

        // Store answer in DP
        return dp[i][M] = best;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of piles: ");
        int n = sc.nextInt();

        int[] piles = new int[n];

        System.out.println("Enter the stones in each pile:");

        for (int i = 0; i < n; i++) {
            piles[i] = sc.nextInt();
        }

        StoneGame obj = new StoneGame();

        int result = obj.stoneGameII(piles);

        System.out.println("Maximum stones Alice can get: " + result);

        sc.close();
    }
}
