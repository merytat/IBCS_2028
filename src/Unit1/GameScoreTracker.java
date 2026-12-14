package Unit1;

import java.util.Scanner;

public class GameScoreTracker {
    public static int totalScore = 0; //Global variable

    public static void addPoints (int points){
        int bonus = 0;
        if (points > 10) {
            bonus = 5;
        }
        totalScore = totalScore + bonus + points;
    }

    public static void roundSummary(){
        String message = "Keep going";
        if (totalScore > 50){
            message = "Great round!";
        }
        System.out.println(message);
        System.out.println("Total score: " + totalScore);
    }

    static void main() {
        Scanner kb = new Scanner(System.in);
        System.out.println("Enter points for round 1: ");
        int points1 = kb.nextInt();
        addPoints(points1);
        System.out.println("Enter points for round 2: ");
        int points2 = kb.nextInt();
        addPoints(points2);
        System.out.println("Enter points for round 3: ");
        int points3 = kb.nextInt();
        addPoints(points3);

        roundSummary();
    }
}

