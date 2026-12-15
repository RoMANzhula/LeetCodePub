package P201_300.P_218_The_Skyline_Problem;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

        int[][] buildings = {
                {2, 9, 10},
                {3, 7, 15},
                {5, 12, 12},
                {15, 20, 10},
                {19, 24, 8}
        };

        System.out.println(solution.getSkyline(buildings));

        int[][] buildings2 = {
                {0, 2, 3},
                {2, 5, 3}
        };

        System.out.println(solution.getSkyline(buildings2));
    }

    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<int[]> events = new ArrayList<>();

        for (int[] building : buildings) {
            int left = building[0];
            int right = building[1];
            int height = building[2];

            events.add(new int[]{left, -height});
            events.add(new int[]{right, height});
        }

        events.sort((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(Collections.reverseOrder());

        maxHeap.offer(0);

        List<List<Integer>> result = new ArrayList<>();

        int prevHeight = 0;

        for (int[] event : events) {
            int x = event[0];
            int height = event[1];

            if (height < 0) {
                maxHeap.offer(-height);
            } else {
                maxHeap.remove(height);
            }

            int currentHeight = maxHeap.peek();

            if (currentHeight != prevHeight) {
                result.add(Arrays.asList(x, currentHeight));
                prevHeight = currentHeight;
            }
        }

        return result;
    }

}

//Complexity:
// time - O(n log n)
// space - O(n)


//A city's skyline is the outer contour of the silhouette formed by all the buildings in that city when viewed from a
// distance. Given the locations and heights of all the buildings, return the skyline formed by these buildings
// collectively.
//The geometric information of each building is given in the array buildings where
// buildings[i] = [lefti, righti, heighti]:
//lefti is the x coordinate of the left edge of the ith building.
//righti is the x coordinate of the right edge of the ith building.
//heighti is the height of the ith building.
//You may assume all buildings are perfect rectangles grounded on an absolutely flat surface at height 0.
//The skyline should be represented as a list of "key points" sorted by their x-coordinate in the
// form [[x1,y1],[x2,y2],...]. Each key point is the left endpoint of some horizontal segment in the skyline except the
// last point in the list, which always has a y-coordinate 0 and is used to mark the skyline's termination where the
// rightmost building ends. Any ground between the leftmost and rightmost buildings should be part of the
// skyline's contour.
//Note: There must be no consecutive horizontal lines of equal height in the output skyline. For
// instance, [...,[2 3],[4 5],[7 5],[11 5],[12 7],...] is not acceptable; the three lines of height 5 should be merged
// into one in the final output as such: [...,[2 3],[4 5],[12 7],...]

//Example 1:
//Input: buildings = [[2,9,10],[3,7,15],[5,12,12],[15,20,10],[19,24,8]]
//Output: [[2,10],[3,15],[7,12],[12,0],[15,10],[20,8],[24,0]]
//Explanation:
//Figure A shows the buildings of the input.
//Figure B shows the skyline formed by those buildings. The red points in figure B represent the key points in the
// output list.

//Example 2:
//Input: buildings = [[0,2,3],[2,5,3]]
//Output: [[0,3],[5,0]]

//Constraints:
//1 <= buildings.length <= 104
//0 <= lefti < righti <= 231 - 1
//1 <= heighti <= 231 - 1
//buildings is sorted by lefti in non-decreasing order.
