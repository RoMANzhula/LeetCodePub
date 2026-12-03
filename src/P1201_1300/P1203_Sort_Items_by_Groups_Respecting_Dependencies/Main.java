package P1201_1300.P1203_Sort_Items_by_Groups_Respecting_Dependencies;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;


public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupCount = m;

        // assign a unique group to every ungrouped item
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }

        // build item and group graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < groupCount; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupCount];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // topologically sort items
        List<Integer> sortedItems = topologicalSort(
                itemGraph, itemIndegree
        );

        if (sortedItems.size() != n) {
            return new int[0];
        }

        // topologically sort groups
        List<Integer> sortedGroups = topologicalSort(
                groupGraph, groupIndegree
        );

        if (sortedGroups.size() != groupCount) {
            return new int[0];
        }

        // group items according to their topological order
        List<List<Integer>> groupedItems = new ArrayList<>();

        for (int i = 0; i < groupCount; i++) {
            groupedItems.add(new ArrayList<>());
        }

        for (int item : sortedItems) {
            groupedItems.get(group[item]).add(item);
        }

        // build the final result following group order
        int[] result = new int[n];
        int index = 0;

        for (int g : sortedGroups) {
            for (int item : groupedItems.get(g)) {
                result[index++] = item;
            }
        }

        return result;
    }

    private List<Integer> topologicalSort(
            List<List<Integer>> graph,
            int[] indegree
    ) {
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            int current = queue.poll();
            result.add(current);

            for (int next : graph.get(current)) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }

}

//Complexity:
// time and space - O(n + m + E)
// n - number of items
// m - originam number of groups
// E - total number of dependencies in beforeItems


//There are n items each belonging to zero or one of m groups where group[i] is the group that the i-th item
// belongs to and it's equal to -1 if the i-th item belongs to no group. The items and the groups are zero indexed. A
// group can have no item belonging to it.
//Return a sorted list of the items such that:
//The items that belong to the same group are next to each other in the sorted list.
//There are some relations between these items where beforeItems[i] is a list containing all the items that should
// come before the i-th item in the sorted array (to the left of the i-th item).
//Return any solution if there is more than one solution and return an empty list if there is no solution.

//Example 1:
//Input: n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3,6],[],[],[]]
//Output: [6,3,4,1,5,2,0,7]

//Example 2:
//Input: n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3],[],[4],[]]
//Output: []
//Explanation: This is the same as example 1 except that 4 needs to be before 6 in the sorted list.

//Constraints:
//1 <= m <= n <= 3 * 104
//group.length == beforeItems.length == n
//-1 <= group[i] <= m - 1
//0 <= beforeItems[i].length <= n - 1
//0 <= beforeItems[i][j] <= n - 1
//i != beforeItems[i][j]
//beforeItems[i] does not contain duplicates elements.
