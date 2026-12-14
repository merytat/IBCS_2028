package Unit1;

import java.util.Scanner;

public class GuessWho {
    static void main() {
        String target = "Taylor Swift";



        Scanner input = new Scanner(System.in);
        
        System.out.println("Clue 1: I am a famous singer-songwriter.");
        String guess = input.nextLine();

        if (guess.equals(target)) {
            System.out.println("You won!");
        } else {
            System.out.println("Clue 2: My fans are called Swifties.");
            guess = input.nextLine();
            if (guess.equals(target)) {
                System.out.println("You won!");
            } else {
                System.out.println("Clue 3: My initials are T.S.");
                guess = input.nextLine();
                if (guess.equals(target)) {
                    System.out.println("You won!");
                } else {
                    System.out.println("Game over! Out of clues.");
                }
            }
        }
    }
}

