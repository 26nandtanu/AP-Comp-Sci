
import java.util.*;

/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: YahtzeeGame.java
    Date: Apr 2, 2025
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/
public class Yahtzee {

    private static final int NUM_DICE = 5;
    private static final int SIDES = 6;
    private static final int NUM_CATEGORIES = 13;
    private static final int ROLLS_PER_TURN = 3;
    private static final String[] CATEGORIES = {
        "Ones", "Twos", "Threes", "Fours", "Fives", "Sixes",
        "Three of a Kind", "Four of a Kind", "Full House", "Small Straight",
        "Large Straight", "Yahtzee", "Chance"
    };

    private int[][] scores;
    private boolean[][] usedCategories;
    private Random random;
    private Scanner scanner;

    public Yahtzee() {
        scores = new int[2][NUM_CATEGORIES];
        usedCategories = new boolean[2][NUM_CATEGORIES];
        random = new Random();
        scanner = new Scanner(System.in);
    }

    private int[] rollDice() {
        int[] dice = new int[NUM_DICE];
        for (int i = 0; i < NUM_DICE; i++) {
            dice[i] = random.nextInt(SIDES) + 1;
        }
        return dice;
    }

    private void rerollDice(int[] dice, boolean[] keep) {
        for (int i = 0; i < NUM_DICE; i++) {
            if (!keep[i]) {
                dice[i] = random.nextInt(SIDES) + 1;
            }
        }
    }

    private int calculateScore(int[] dice, int category) {
        Arrays.sort(dice);
        int score = 0;
        int[] counts = new int[SIDES + 1];
        for (int die : dice) {
            counts[die]++;
        }

        switch (category) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                score = counts[category + 1] * (category + 1);
                break;
            case 6: // Three of a Kind
                for (int count : counts) {
                    if (count >= 3) {
                        score = Arrays.stream(dice).sum();
                    }
                }
                break;
            case 7: // Four of a Kind
                for (int count : counts) {
                    if (count >= 4) {
                        score = Arrays.stream(dice).sum();
                    }
                }
                break;
            case 8: // Full House (3 of one, 2 of another)
                boolean three = false,
                 two = false;
                for (int count : counts) {
                    if (count == 3) {
                        three = true;
                    }
                    if (count == 2) {
                        two = true;
                    }
                }
                if (three && two) {
                    score = 25;
                }
                break;
            case 9: // Small Straight
                if (isStraight(counts, 4)) {
                    score = 30;
                }
                break;
            case 10: // Large Straight
                if (isStraight(counts, 5)) {
                    score = 40;
                }
                break;
            case 11: // Yahtzee (Five of a Kind)
                for (int count : counts) {
                    if (count == 5) {
                        score = 50;
                    }
                }
                break;
            case 12: // Chance
                score = Arrays.stream(dice).sum();
                break;
        }
        return score;
    }

    private boolean isStraight(int[] counts, int length) {
        int consecutive = 0;
        for (int i = 1; i <= SIDES; i++) {
            if (counts[i] > 0) {
                consecutive++;
                if (consecutive >= length) {
                    return true;
                }
            } else {
                consecutive = 0;
            }
        }
        return false;
    }

    private void playTurn(int player) {
        System.out.println("It's Player " + (player + 1) + "turn");
        int[] dice = rollDice();
        for (int roll = 1; roll < ROLLS_PER_TURN; roll++) {
            System.out.println("Roll " + roll + ": " + Arrays.toString(dice));
            System.out.println("Which ones do you want to reroll? (0 - reroll, 1 - keep WITH SPACES IN BETWEEN THE NUMBERS)");
            boolean[] keep = new boolean[NUM_DICE];
            String input = scanner.nextLine();
            String[] tokens = input.split(" ");
            for (int i = 0; i < NUM_DICE; i++) {
                keep[i] = tokens[i].equals("1");
            }
            rerollDice(dice, keep);
        }
        System.out.println("Final Roll: " + Arrays.toString(dice));
        int category;
        while (true) {
            System.out.println("Available categories: ");
            for (int i = 0; i < NUM_CATEGORIES; i++) {
                if (!usedCategories[player][i]) {
                    System.out.println(i + ": " + CATEGORIES[i]);
                }
            }
            System.out.println("Choose your category to use: ");
            category = scanner.nextInt();
            scanner.nextLine();
            if (category >= 0 && category < NUM_CATEGORIES && !usedCategories[player][category]) {
                break;
            }
            System.out.println("Invalid choice. Pick an available category.");
        }
        int score = calculateScore(dice, category);
        scores[player][category] = score;
        usedCategories[player][category] = true;
        System.out.println("Scored " + score + " points in " + CATEGORIES[category]);
    }

    private void playGame() {
        for (int round = 0; round < NUM_CATEGORIES; round++) {
            playTurn(0);
            playTurn(1);
        }
        int score1 = Arrays.stream(scores[0]).sum();
        int score2 = Arrays.stream(scores[1]).sum();
        System.out.println("Final Scores:");
        System.out.println("Player 1: " + score1);
        System.out.println("Player 2: " + score2);
        if (score1 > score2) {
            System.out.println("Player 1 wins!");
        } else if (score2 > score1) {
            System.out.println("Player 2 wins!");
        } else {
            System.out.println("It's a tie!");
        }
    }

    public static void main(String[] args) {
        Yahtzee game = new Yahtzee();
        game.playGame();
    }
}
