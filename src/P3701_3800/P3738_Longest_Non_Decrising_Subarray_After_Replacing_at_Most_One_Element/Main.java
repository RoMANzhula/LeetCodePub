package P3701_3800.P3738_Longest_Non_Decrising_Subarray_After_Replacing_at_Most_One_Element;

public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

        int[] nums1 = {1, 2, 3, 1, 2};
        System.out.println(solution.longestSubarray(nums1)); // 4

        int[] nums2 = {2, 2, 2, 2, 2};
        System.out.println(solution.longestSubarray(nums2)); // 5

        int[] nums3 = {1};
        System.out.println(solution.longestSubarray(nums3)); // 1

        int[] nums4 = {5, 4, 3, 2, 1};
        System.out.println(solution.longestSubarray(nums4)); // 2

    }

    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            left[i] = 1;

            if (i > 0 && nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 1; i >= 0; i--) {
            right[i] = 1;

            if (i < n - 1 && nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int answer = 1;

        for (int i = 0; i < n; i++) {
            answer = Math.max(answer, left[i]);
            answer = Math.max(answer, right[i]);

            int l = i > 0 ? left[i - 1] : 0;
            int r = i < n - 1 ? right[i + 1] : 0;

            if (i > 0 && i < n - 1) {
                if (nums[i - 1] <= nums[i + 1]) {
                    answer = Math.max(answer, l + r + 1);
                }
            }

            if (i > 0) {
                answer = Math.max(answer, l + 1);
            }

            if (i < n - 1) {
                answer = Math.max(answer, r + 1);
            }
        }

        return answer;
    }

}

//Complexity:
// time and space - O(n)


//You are given an integer array nums.
//You are allowed to replace at most one element in the array with any other integer value of your choice.
//Return the length of the longest non-decreasing subarray that can be obtained after performing at most one
// replacement.
//An array is said to be non-decreasing if each element is greater than or equal to its previous one (if it exists).

//Example 1:
//Input: nums = [1,2,3,1,2]
//Output: 4
//Explanation:
//Replacing nums[3] = 1 with 3 gives the array [1, 2, 3, 3, 2].
//The longest non-decreasing subarray is [1, 2, 3, 3], which has a length of 4.

//Example 2:
//Input: nums = [2,2,2,2,2]
//Output: 5
//Explanation:
//All elements in nums are equal, so it is already non-decreasing and the entire nums forms a subarray of length 5.

//Constraints:
//1 <= nums.length <= 105
//-109 <= nums[i] <= 109
