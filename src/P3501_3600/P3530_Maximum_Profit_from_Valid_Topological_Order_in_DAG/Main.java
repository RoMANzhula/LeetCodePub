package P3501_3600.P3530_Maximum_Profit_from_Valid_Topological_Order_in_DAG;

import java.util.Arrays;


public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

        int n1 = 2;
        int[][] edges1 = {{0, 1}};
        int[] score1 = {2, 3};

        System.out.println(solution.maxProfit(n1, edges1, score1)); // 8

        int n2 = 3;
        int[][] edges2 = {{0, 1}, {0, 2}};
        int[] score2 = {1, 6, 3};

        System.out.println(solution.maxProfit(n2, edges2, score2)); // 25
    }

    public int maxProfit(int n, int[][] edges, int[] score) {
        int totalMasks = 1 << n;

        int[] predecessors = new int[n];

        for (int[] edge : edges) {
            predecessors[edge[1]] |= (1 << edge[0]);
        }

        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                int bit = 1 << v;

                if ((mask & bit) != 0) {
                    continue;
                }

                if ((predecessors[v] & mask) != predecessors[v]) {
                    continue;
                }

                int newMask = mask | bit;

                int newProfit = dp[mask] + score[v] * position;

                dp[newMask] = Math.max(dp[newMask], newProfit);
            }
        }

        return dp[totalMasks - 1];
    }

}


//You are given a Directed Acyclic Graph (DAG) with n nodes labeled from 0 to n - 1, represented by a 2D array
// edges, where edges[i] = [ui, vi] indicates a directed edge from node ui to vi. Each node has an associated score
// given in an array score, where score[i] represents the score of node i.
//You must process the nodes in a valid topological order. Each node is assigned a 1-based position in the
// processing order.
//The profit is calculated by summing up the product of each node's score and its position in the ordering.
//Return the maximum possible profit achievable with an optimal topological order.
//A topological order of a DAG is a linear ordering of its nodes such that for every directed edge u → v, node u
// comes before v in the ordering.

//Example 1:
//Input: n = 2, edges = [[0,1]], score = [2,3]
//Output: 8
//Explanation:
//Node 1 depends on node 0, so a valid order is [0, 1].
//Node	Processing Order	Score	Multiplier	Profit Calculation
//  0	    1st	              2	        1	        2 × 1 = 2
//  1	    2nd	              3	        2	        3 × 2 = 6
//The maximum total profit achievable over all valid topological orders is 2 + 6 = 8.

//Example 2:
//Input: n = 3, edges = [[0,1],[0,2]], score = [1,6,3]
//Output: 25
//Explanation:
//Nodes 1 and 2 depend on node 0, so the most optimal valid order is [0, 2, 1].
//Node	Processing Order	Score	Multiplier	Profit Calculation
//  0	        1st	          1	        1	        1 × 1 = 1
//  2	        2nd	          3	        2	        3 × 2 = 6
//  1	        3rd	          6	        3	        6 × 3 = 18
//The maximum total profit achievable over all valid topological orders is 1 + 6 + 18 = 25.

//Constraints:
//1 <= n == score.length <= 22
//1 <= score[i] <= 105
//0 <= edges.length <= n * (n - 1) / 2
//edges[i] == [ui, vi] denotes a directed edge from ui to vi.
//0 <= ui, vi < n
//ui != vi
//The input graph is guaranteed to be a DAG.
//There are no duplicate edges.
