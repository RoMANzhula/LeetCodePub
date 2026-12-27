package P3801_3900.P3894_Traffic_Signal_Color;

public class Main {

    public static void main(String[] args) {
        Main solution = new Main();

        System.out.println(solution.trafficSignal(60));  // Red
        System.out.println(solution.trafficSignal(5));   // Invalid
        System.out.println(solution.trafficSignal(0));   // Green
        System.out.println(solution.trafficSignal(30));  // Orange
        System.out.println(solution.trafficSignal(90));  // Red
        System.out.println(solution.trafficSignal(100)); // Invalid
    }

    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        }

        if (timer == 30) {
            return "Orange";
        }

        if (timer > 30 && timer <= 90) {
            return "Red";
        }

        return "Invalid";
    }

}

//Complexity:
// time and space - O(1)


//You are given an integer timer representing the remaining time (in seconds) on a traffic signal.
//The signal follows these rules:
//If timer == 0, the signal is "Green"
//If timer == 30, the signal is "Orange"
//If 30 < timer <= 90, the signal is "Red"
//Return the current state of the signal. If none of the above conditions are met, return "Invalid".

//Example 1:
//Input: timer = 60
//Output: "Red"
//Explanation:
//Since timer = 60, and 30 < timer <= 90, the answer is "Red".

//Example 2:
//Input: timer = 5
//Output: "Invalid"
//Explanation:
//Since timer = 5, it does not satisfy any of the given conditions, the answer is "Invalid".

//Constraints:
//0 <= timer <= 1000
