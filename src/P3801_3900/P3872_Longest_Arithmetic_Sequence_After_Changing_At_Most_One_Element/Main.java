package P3801_3900.P3872_Longest_Arithmetic_Sequence_After_Changing_At_Most_One_Element;

public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

        int[] nums1 = {9, 7, 5, 10, 1};
        System.out.println(solution.longestArithmetic(nums1));

        int[] nums2 = {1, 2, 6, 7};
        System.out.println(solution.longestArithmetic(nums2));

        int[] nums3 = {1, 3, 5, 7, 9};
        System.out.println(solution.longestArithmetic(nums3));

        int[] nums4 = {1, 5, 3, 7, 9};
        System.out.println(solution.longestArithmetic(nums4));
    }

    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] diff = new int[n - 1];
        int[] left = new int[n - 1];
        int[] right = new int[n - 1];

        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        left[0] = 1;

        for (int i = 1; i < n - 1; i++) {
            left[i] = diff[i] == diff[i - 1]
                    ? left[i - 1] + 1
                    : 1;
        }

        right[n - 2] = 1;

        for (int i = n - 3; i >= 0; i--) {
            right[i] = diff[i] == diff[i + 1]
                    ? right[i + 1] + 1
                    : 1;
        }

        int maxRun = 1;

        for (int len : left) {
            maxRun = Math.max(maxRun, len + 1);
        }

        int answer = maxRun;

        if (maxRun < n) {
            answer = maxRun + 1;
        }

        for (int k = 1; k < n - 1; k++) {

            int delta = nums[k + 1] - nums[k - 1];

            if (delta % 2 != 0) {
                continue;
            }

            int d = delta / 2;

            int leftCount = 0;
            int rightCount = 0;

            if (k - 2 >= 0 && diff[k - 2] == d) {
                leftCount = left[k - 2];
            }

            if (k + 1 < n - 1 && diff[k + 1] == d) {
                rightCount = right[k + 1];
            }

            int currentLength = leftCount + rightCount + 3;

            answer = Math.max(answer, currentLength);
        }

        return answer;
    }

}

//Complexity:
// time and space - O(n)


//You are given an integer array nums.
//A subarray is arithmetic if the difference between consecutive elements in the subarray is constant.
//You can replace at most one element in nums with any integer. Then, you select an arithmetic subarray from nums.
//Return an integer denoting the maximum length of the arithmetic subarray you can select.

//Example 1:
//Input: nums = [9,7,5,10,1]
//Output: 5
//Explanation:
//Replace nums[3] = 10 with 3. The array becomes [9, 7, 5, 3, 1].
//Select the subarray [9, 7, 5, 3, 1], which is arithmetic because consecutive elements have a common difference of -2.

//Example 2:
//Input: nums = [1,2,6,7]
//Output: 3
//Explanation:
//Replace nums[0] = 1 with -2. The array becomes [-2, 2, 6, 7].
//Select the subarray [-2, 2, 6, 7], which is arithmetic because consecutive elements have a common difference of 4.

//Constraints:
//4 <= nums.length <= 105
//1 <= nums[i] <= 105
