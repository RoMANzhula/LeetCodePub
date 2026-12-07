package P201_300.P215_Kth_Largest_Element_in_an_Array;

import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

        int[] nums1 = {3, 2, 1, 5, 6, 4};
        System.out.println(solution.findKthLargest(nums1, 2)); // 5

        int[] nums2 = {3, 2, 3, 1, 2, 4, 5, 5, 6};
        System.out.println(solution.findKthLargest(nums2, 4)); // 4
    }

    private final Random random = new Random();

    public int findKthLargest(int[] nums, int k) {
        int target = nums.length - k;

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int pivot = nums[left + random.nextInt(right - left + 1)];

            int less = left;
            int current = left;
            int greater = right;

            while (current <= greater) {
                if (nums[current] < pivot) {
                    swap(nums, less, current);
                    less++;
                    current++;
                } else if (nums[current] > pivot) {
                    swap(nums, current, greater);
                    greater--;
                } else {
                    current++;
                }
            }

            if (target < less) {
                right = less - 1;
            } else if (target > greater) {
                left = greater + 1;
            } else {
                return pivot;
            }
        }

        return -1;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

}

//Complexity:
// time - O(n^2)
// space - O(1)


//Given an integer array nums and an integer k, return the kth largest element in the array.
//Note that it is the kth largest element in the sorted order, not the kth distinct element.
//Can you solve it without sorting?

//Example 1:
//Input: nums = [3,2,1,5,6,4], k = 2
//Output: 5

//Example 2:
//Input: nums = [3,2,3,1,2,4,5,5,6], k = 4
//Output: 4

//Constraints:
//1 <= k <= nums.length <= 105
//-104 <= nums[i] <= 104
