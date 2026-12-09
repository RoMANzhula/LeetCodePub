package P2301_2400.P2301_Match_Substring_After_Replacement;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

        String s1 = "fool3e7bar";
        String sub1 = "leet";
        char[][] mappings1 = {
                {'e', '3'},
                {'t', '7'},
                {'t', '8'}
        };

        System.out.println(solution.matchReplacement(s1, sub1, mappings1));

        String s2 = "fooleetbar";
        String sub2 = "f00l";
        char[][] mappings2 = {
                {'o', '0'}
        };

        System.out.println(solution.matchReplacement(s2, sub2, mappings2));

        String s3 = "Fool33tbaR";
        String sub3 = "leetd";
        char[][] mappings3 = {
                {'e', '3'},
                {'t', '7'},
                {'t', '8'},
                {'d', 'b'},
                {'p', 'b'}
        };

        System.out.println(solution.matchReplacement(s3, sub3, mappings3));
    }

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Set<String> allowed = new HashSet<>();

        for (char[] mapping : mappings) {
            allowed.add(mapping[0] + "," + mapping[1]);
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean match = true;

            for (int j = 0; j < m; j++) {
                char original = sub.charAt(j);
                char target = s.charAt(i + j);

                if (original != target &&
                        !allowed.contains(original + "," + target)) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }

}

//Complexity:
// time - O(k + n + m)
// space - O(k)
// n = length of s
// m = length of sub
// k = number of mappings


//You are given two strings s and sub. You are also given a 2D character array mappings where
// mappings[i] = [oldi, newi] indicates that you may perform the following operation any number of times:
//Replace a character oldi of sub with newi.
//Each character in sub cannot be replaced more than once.
//Return true if it is possible to make sub a substring of s by replacing zero or more characters according to
// mappings. Otherwise, return false.
//A substring is a contiguous non-empty sequence of characters within a string.

//Example 1:
//Input: s = "fool3e7bar", sub = "leet", mappings = [["e","3"],["t","7"],["t","8"]]
//Output: true
//Explanation: Replace the first 'e' in sub with '3' and 't' in sub with '7'.
//Now sub = "l3e7" is a substring of s, so we return true.

//Example 2:
//Input: s = "fooleetbar", sub = "f00l", mappings = [["o","0"]]
//Output: false
//Explanation: The string "f00l" is not a substring of s and no replacements can be made.
//Note that we cannot replace '0' with 'o'.

//Example 3:
//Input: s = "Fool33tbaR", sub = "leetd", mappings = [["e","3"],["t","7"],["t","8"],["d","b"],["p","b"]]
//Output: true
//Explanation: Replace the first and second 'e' in sub with '3' and 'd' in sub with 'b'.
//Now sub = "l33tb" is a substring of s, so we return true.

//Constraints:
//1 <= sub.length <= s.length <= 5000
//0 <= mappings.length <= 1000
//mappings[i].length == 2
//oldi != newi
//s and sub consist of uppercase and lowercase English letters and digits.
//oldi and newi are either uppercase or lowercase English letters or digits.
