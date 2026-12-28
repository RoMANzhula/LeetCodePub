package P3901_4000.P3964_Minimum_Lights_to_illuminate_a_Road;

public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

        int[] lights1 = {0, 0, 0, 0};
        System.out.println(solution.minLights(lights1)); // 2

        int[] lights2 = {0, 0, 0, 2, 0};
        System.out.println(solution.minLights(lights2)); // 1

        int[] lights3 = {0, 0, 0, 0, 0};
        System.out.println(solution.minLights(lights3)); // 2
    }

    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int[] visible = new int[n];
        int coverage = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];
            visible[i] = coverage > 0 ? 1 : 0;
        }

        int answer = 0;
        int i = 0;

        while (i < n) {
            if (visible[i] == 1) {
                i++;
                continue;
            }

            answer++;

            int position = Math.min(i + 1, n - 1);

            for (int j = Math.max(0, position - 1);
                 j <= Math.min(n - 1, position + 1);
                 j++) {
                visible[j] = 1;
            }

            i++;
        }

        return answer;
    }

}

//Complexity:
// time and space - O(n)


//You are given an integer array lights of length n, representing positions 0 through n - 1 on a road.
//For each position i:
//If lights[i] = v, where v > 0, there is a working bulb at position i that illuminates every position from
// max(0, i - v) to min(n - 1, i + v), inclusive.
//If lights[i] = 0, there is no working bulb at position i.
//A position is visible if it is illuminated by at least one working bulb.
//You may install additional bulbs at any positions. Each additional bulb installed at position j illuminates
// positions from max(0, j - 1) to min(n - 1, j + 1), inclusive.
//Return the minimum number of additional bulbs required to make every position on the road visible.

//Example 1:
//Input: lights = [0,0,0,0]
//Output: 2
//Explanation:
//One optimal placement is:
//Install an additional bulb at position 1, illuminating positions [0, 1, 2].
//Install an additional bulb at position 3, illuminating positions [2, 3].
//Therefore, the minimum number of additional bulbs required is 2.

//Example 2:
//Input: lights = [0,0,0,2,0]
//Output: 1
//Explanation:
//Since lights[3] = 2, the working bulb at position 3 illuminates positions [1, 2, 3, 4].
//Installing an additional bulb at position 1 illuminates positions [0, 1, 2], making every position visible.
//Therefore, the minimum number of additional bulbs required is 1.

//Constraints:
//1 <= n == lights.length <= 105
//0 <= lights[i] <= n
