
import java.util.*;

/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: TennisTournamentPointsCalculator.java
    Date: Jan 5, 2025
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/

public class TennisTournamentPointsCalculator {

    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Input number of matches
            System.out.println("Enter the number of matches:");
            int n = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            // Map to store players and their points
            Map<String, Integer> playerPoints = new HashMap<>();

            // Process each match
            for (int i = 0; i < n; i++) {
                System.out.println("Enter Player 1's name and score:");
                String player1 = scanner.next();
                int score1 = scanner.nextInt();

                System.out.println("Enter Player 2's name and score:");
                String player2 = scanner.next();
                int score2 = scanner.nextInt();

                // Determine winner and loser
                String winner, loser;
                int winnerScore, loserScore;
                if (score1 > score2) {
                    winner = player1;
                    winnerScore = score1;
                    loser = player2;
                    loserScore = score2;
                } else {
                    winner = player2;
                    winnerScore = score2;
                    loser = player1;
                    loserScore = score1;
                }

                // Update points for winner
                playerPoints.put(winner, playerPoints.getOrDefault(winner, 0) + 3);

                // Update points for loser
                if (Math.abs(winnerScore - loserScore) <= 2) {
                    playerPoints.put(loser, playerPoints.getOrDefault(loser, 0) + 1);
                } else {
                    playerPoints.put(loser, playerPoints.getOrDefault(loser, 0));
                }
            }

            // Sort players by points and name
            List<Map.Entry<String, Integer>> standings = new ArrayList<>(playerPoints.entrySet());
            standings.sort((a, b) -> {
                if (!b.getValue().equals(a.getValue())) {
                    return b.getValue() - a.getValue(); // Sort by points descending
                }
                return a.getKey().compareTo(b.getKey()); // Sort by name ascending
            });

            // Output final standings
            System.out.println("Final Standings:");
            for (Map.Entry<String, Integer> entry : standings) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }
