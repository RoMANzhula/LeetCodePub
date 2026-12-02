package P1201_1300.P1202_Smallest_String_With_Swaps;

import java.util.*;


public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

        List<List<Integer>> pairs1 = Arrays.asList(
                Arrays.asList(0, 3),
                Arrays.asList(1, 2)
        );

        System.out.println(
                solution.smallestStringWithSwaps("dcab", pairs1)
        );


        List<List<Integer>> pairs2 = Arrays.asList(
                Arrays.asList(0, 3),
                Arrays.asList(1, 2),
                Arrays.asList(0, 2)
        );

        System.out.println(
                solution.smallestStringWithSwaps("dcab", pairs2)
        );


        List<List<Integer>> pairs3 = Arrays.asList(
                Arrays.asList(0, 1),
                Arrays.asList(1, 2)
        );

        System.out.println(
                solution.smallestStringWithSwaps("cba", pairs3)
        );
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        int[] parent = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // connect indices that can be swapped
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            union(parent, rank, a, b);
        }

        // group characters by connected component
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);

            map.computeIfAbsent(root, k -> new PriorityQueue<>())
                    .offer(s.charAt(i));
        }

        // build the lexicographically smallest string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);

            result.append(map.get(root).poll());
        }

        return result.toString();
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }

    private void union(int[] parent, int[] rank, int a, int b) {
        int rootA = find(parent, a);
        int rootB = find(parent, b);

        if (rootA == rootB) {
            return;
        }

        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
    }

}


//You are given a string s, and an array of pairs of indices in the string pairs where pairs[i] = [a, b] indicates 2
// indices(0-indexed) of the string.
//You can swap the characters at any pair of indices in the given pairs any number of times.
//Return the lexicographically smallest string that s can be changed to after using the swaps.

//Example 1:
//Input: s = "dcab", pairs = [[0,3],[1,2]]
//Output: "bacd"
//Explaination:
//Swap s[0] and s[3], s = "bcad"
//Swap s[1] and s[2], s = "bacd"

//Example 2:
//Input: s = "dcab", pairs = [[0,3],[1,2],[0,2]]
//Output: "abcd"
//Explaination:
//Swap s[0] and s[3], s = "bcad"
//Swap s[0] and s[2], s = "acbd"
//Swap s[1] and s[2], s = "abcd"

//Example 3:
//Input: s = "cba", pairs = [[0,1],[1,2]]
//Output: "abc"
//Explaination:
//Swap s[0] and s[1], s = "bca"
//Swap s[1] and s[2], s = "bac"
//Swap s[0] and s[1], s = "abc"

//Constraints:
//1 <= s.length <= 10^5
//0 <= pairs.length <= 10^5
//0 <= pairs[i][0], pairs[i][1] < s.length
//s only contains lower case English letters.
