import java.util.Random;

public class DeckOfCards {

    public static void main(String[] args) {

        String[] suits = {"Clubs", "Diamonds", "Hearts", "Spades"};

        String[] ranks = {
                "2", "3", "4", "5", "6", "7",
                "8", "9", "10", "Jack",
                "Queen", "King", "Ace"
        };

        String[] deck = new String[52];

        int index = 0;

        // Initialize Deck
        for (String suit : suits) {
            for (String rank : ranks) {
                deck[index++] = rank + " of " + suit;
            }
        }

        // Shuffle Cards
        Random random = new Random();

        for (int i = 0; i < deck.length; i++) {

            int r = random.nextInt(52);

            String temp = deck[i];
            deck[i] = deck[r];
            deck[r] = temp;
        }

        // Distribute Cards
        String[][] players = new String[4][9];

        index = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 9; j++) {
                players[i][j] = deck[index++];
            }
        }

        // Print Cards
        for (int i = 0; i < 4; i++) {

            System.out.println("\nPlayer " + (i + 1) + " Cards:");

            for (int j = 0; j < 9; j++) {
                System.out.println(players[i][j]);
            }
        }
    }
}