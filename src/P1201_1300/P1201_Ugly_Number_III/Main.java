package P1201_1300.P1201_Ugly_Number_III;

public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

        System.out.println(solution.nthUglyNumber(3, 2, 3, 5));
        System.out.println(solution.nthUglyNumber(4, 2, 3, 4));
        System.out.println(solution.nthUglyNumber(5, 2, 11, 13));
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        long left = 1;
        long right = 2_000_000_000L;

        while (left < right) {
            long mid = left + (right - left) / 2;

            long count = mid / a
                    + mid / b
                    + mid / c
                    - mid / ab
                    - mid / ac
                    - mid / bc
                    + mid / abc;

            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    private long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }

}


//An ugly number is a positive integer that is divisible by a, b, or c.
//Given four integers n, a, b, and c, return the nth ugly number.

//Example 1:
//Input: n = 3, a = 2, b = 3, c = 5
//Output: 4
//Explanation: The ugly numbers are 2, 3, 4, 5, 6, 8, 9, 10... The 3rd is 4.

//Example 2:
//Input: n = 4, a = 2, b = 3, c = 4
//Output: 6
//Explanation: The ugly numbers are 2, 3, 4, 6, 8, 9, 10, 12... The 4th is 6.

//Example 3:
//Input: n = 5, a = 2, b = 11, c = 13
//Output: 10
//Explanation: The ugly numbers are 2, 4, 6, 8, 10, 11, 12, 13... The 5th is 10.

//Constraints:
//1 <= n, a, b, c <= 109
//1 <= a * b * c <= 1018
//It is guaranteed that the result will be in range [1, 2 * 109].
