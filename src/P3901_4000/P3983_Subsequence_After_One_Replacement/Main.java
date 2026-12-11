package P3901_4000.P3983_Subsequence_After_One_Replacement;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

        System.out.println(solution.canMakeSubsequence("cat", "chat")); // true
        System.out.println(solution.canMakeSubsequence("plane", "apple")); // false
        System.out.println(solution.canMakeSubsequence("ws", "xwxt")); // true
        System.out.println(solution.canMakeSubsequence("az", "bzy")); // true
    }

    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        int[] pref = new int[n];
        int[] suff = new int[n];

        Arrays.fill(pref, -1);
        Arrays.fill(suff, -1);

        int i = 0;
        int j = 0;

        while (j < m) {
            if (s.charAt(i) == t.charAt(j)) {
                pref[i] = j;
                i++;

                if (i == n) {
                    break;
                }
            }
            j++;
        }

        i = n - 1;
        j = m - 1;

        while (j >= 0) {
            if (s.charAt(i) == t.charAt(j)) {
                suff[i] = j;
                i--;

                if (i == -1) {
                    break;
                }
            }
            j--;
        }

        if (n == 1 || pref[n - 1] != -1) {
            return true;
        }

        if ((suff[1] != -1 && suff[1] > 0) ||
                (pref[n - 2] != -1 && pref[n - 2] < m - 1)) {
            return true;
        }

        for (i = 1; i < n - 1; i++) {
            int left = pref[i - 1];
            int right = suff[i + 1];

            if (left != -1 && right != -1 && left < right - 1) {
                return true;
            }
        }

        return false;
    }

}

//Complexity:
// time - O(n + m)
// space - O(n)


//You are given two strings s and t consisting of lowercase English letters.
//You may choose at most one index in s and replace the character at that index with any lowercase English letter.
//Return true if it is possible to make s a subsequence of t; otherwise, return false.

//Example 1:
//Input: s = "cat", t = "chat"
//Output: true
//Explanation:
//Replace s[1] from 'a' to 'h'. The resulting string is "cht".
//"cht" is a subsequence of "chat" because we can match 'c', 'h', and 't' in order.

//Example 2:
//Input: s = "plane", t = "apple"
//Output: false
//Explanation:
//The characters 'p', 'l', and 'e' can be matched in t, but the remaining characters cannot be matched while
// preserving the required order.
//Even after replacing any one character in s, it is impossible to make s a subsequence of t.

//Constraints:
//1 <= s.length, t.length <= 105
//s and t consist only of lowercase English letters.
