package P2001_2100.P2086_Minimum_Number_of_Food_Buckets_to_Feed_the_Hamsters;


public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

        String hamsters1 = "H..H";
        System.out.println(solution.minimumBuckets(hamsters1)); // 2

        String hamsters2 = ".H.H.";
        System.out.println(solution.minimumBuckets(hamsters2)); // 1

        String hamsters3 = ".HHH.";
        System.out.println(solution.minimumBuckets(hamsters3)); // -1
    }

    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] != 'H') {
                continue;
            }

            // already fed by a bucket on the left
            if (i > 0 && arr[i - 1] == 'B') {
                continue;
            }

            // prefer placing a bucket on the right
            if (i + 1 < n && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                buckets++;
            }
            // otherwise, place a bucket on the left
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'B';
                buckets++;
            }
            // no available position
            else {
                return -1;
            }
        }

        return buckets;
    }

}

//Complexity:
// time and space - O(n)


//You are given a 0-indexed string hamsters where hamsters[i] is either:
//'H' indicating that there is a hamster at index i, or
//'.' indicating that index i is empty.
//You will add some number of food buckets at the empty indices in order to feed the hamsters. A hamster can be fed if
// there is at least one food bucket to its left or to its right. More formally, a hamster at index i can be fed if
// you place a food bucket at index i - 1 and/or at index i + 1.
//Return the minimum number of food buckets you should place at empty indices to feed all the hamsters or -1 if it
// is impossible to feed all of them.

//Example 1:
//Input: hamsters = "H..H"
//Output: 2
//Explanation: We place two food buckets at indices 1 and 2.
//It can be shown that if we place only one food bucket, one of the hamsters will not be fed.

//Example 2:
//Input: hamsters = ".H.H."
//Output: 1
//Explanation: We place one food bucket at index 2.

//Example 3:
//Input: hamsters = ".HHH."
//Output: -1
//Explanation: If we place a food bucket at every empty index as shown, the hamster at index 2 will not be able to eat.

//Constraints:
//1 <= hamsters.length <= 105
//hamsters[i] is either'H' or '.'.
