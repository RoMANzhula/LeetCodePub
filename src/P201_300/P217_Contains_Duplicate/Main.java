package P201_300.P217_Contains_Duplicate;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

        int[] nums1 = {1, 2, 3, 1};
        int[] nums2 = {1, 2, 3, 4};
        int[] nums3 = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2};

        System.out.println(solution.containsDuplicate(nums1)); // true
        System.out.println(solution.containsDuplicate(nums2)); // false
        System.out.println(solution.containsDuplicate(nums3)); // true
    }

    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }

        return false;
    }

}

//Complexity:
// time and space - O(n)


//Given an integer array nums, return true if any value appears at least twice in the array, and return false if
// every element is distinct.

//Example 1:
//Input: nums = [1,2,3,1]
//Output: true
//Explanation:
//The element 1 occurs at the indices 0 and 3.

//Example 2:
//Input: nums = [1,2,3,4]
//Output: false
//Explanation:
//All elements are distinct.

//Example 3:
//Input: nums = [1,1,1,3,3,4,3,2,4,2]
//Output: true

//Constraints:
//1 <= nums.length <= 105
//-109 <= nums[i] <= 109
