package P2001_2100.P2060_Check_if_an_Original_String_Exists_Given_Two_Encoded_Strings;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

        System.out.println(solution.possiblyEquals("a2b", "a1b")); // false
        System.out.println(solution.possiblyEquals("112s", "g841")); // true
        System.out.println(solution.possiblyEquals("ab", "a2")); // false
        System.out.println(solution.possiblyEquals("internationalization", "i18n")); // true
        System.out.println(solution.possiblyEquals("a", "1")); // true
    }


    private Set<String> visited;

    public boolean possiblyEquals(String s1, String s2) {
        visited = new HashSet<>();
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        String state = i + "," + j + "," + diff;

        if (visited.contains(state)) {
            return false;
        }

        visited.add(state);

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length()
                    && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    return true;
                }
            }
        }

        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < s2.length()
                    && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    return true;
                }
            }
        }

        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                return true;
            }
        }

        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                return true;
            }
        }

        if (diff == 0 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))) {

            if (s1.charAt(i) == s2.charAt(j)) {
                return dfs(s1, s2, i + 1, j + 1, 0);
            }
        }

        return false;
    }

}

//Complexity:
// time and space - O(n * m * D)
// n - length of s1
// m - length of s2
// D - maximum possible absolute difference between represented lengths


//An original string, consisting of lowercase English letters, can be encoded by the following steps:
//Arbitrarily split it into a sequence of some number of non-empty substrings.
//Arbitrarily choose some elements (possibly none) of the sequence, and replace each with its length (as a
// numeric string).
//Concatenate the sequence as the encoded string.
//For example, one way to encode an original string "abcdefghijklmnop" might be:
//Split it as a sequence: ["ab", "cdefghijklmn", "o", "p"].
//Choose the second and third elements to be replaced by their lengths, respectively. The sequence
// becomes ["ab", "12", "1", "p"].
//Concatenate the elements of the sequence to get the encoded string: "ab121p".
//Given two encoded strings s1 and s2, consisting of lowercase English letters and digits 1-9 (inclusive), return
// true if there exists an original string that could be encoded as both s1 and s2. Otherwise, return false.
//Note: The test cases are generated such that the number of consecutive digits in s1 and s2 does not exceed 3.

//Example 1:
//Input: s1 = "internationalization", s2 = "i18n"
//Output: true
//Explanation: It is possible that "internationalization" was the original string.
//- "internationalization"
//  -> Split:       ["internationalization"]
//  -> Do not replace any element
//  -> Concatenate:  "internationalization", which is s1.
//- "internationalization"
//  -> Split:       ["i", "nternationalizatio", "n"]
//  -> Replace:     ["i", "18",                 "n"]
//  -> Concatenate:  "i18n", which is s2

//Example 2:
//Input: s1 = "l123e", s2 = "44"
//Output: true
//Explanation: It is possible that "leetcode" was the original string.
//- "leetcode"
//  -> Split:      ["l", "e", "et", "cod", "e"]
//  -> Replace:    ["l", "1", "2",  "3",   "e"]
//  -> Concatenate: "l123e", which is s1.
//- "leetcode"
//  -> Split:      ["leet", "code"]
//  -> Replace:    ["4",    "4"]
//  -> Concatenate: "44", which is s2.

//Example 3:
//Input: s1 = "a5b", s2 = "c5b"
//Output: false
//Explanation: It is impossible.
//- The original string encoded as s1 must start with the letter 'a'.
//- The original string encoded as s2 must start with the letter 'c'.

//Constraints:
//1 <= s1.length, s2.length <= 40
//s1 and s2 consist of digits 1-9 (inclusive), and lowercase English letters only.
//The number of consecutive digits in s1 and s2 does not exceed 3.
