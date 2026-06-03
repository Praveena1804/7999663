import java.util.*;

class GuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = new Random().nextInt(100) + 1;
        int guess;

        do {
            System.out.print("Guess: ");
            guess = sc.nextInt();

            if(guess > number)
                System.out.println("Too High");
            else if(guess < number)
                System.out.println("Too Low");

        } while(guess != number);

        System.out.println("Correct!");
    }
}