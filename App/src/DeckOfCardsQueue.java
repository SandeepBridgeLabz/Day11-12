import java.util.Random;

class Node {
    String data;
    Node next;

    Node(String data) {
        this.data = data;
    }
}

class Queue {

    Node front, rear;

    void enqueue(String data) {

        Node newNode = new Node(data);

        if (rear == null) {
            front = rear = newNode;
            return;
        }

        rear.next = newNode;
        rear = newNode;
    }

    void display() {

        Node temp = front;

        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}

class Player {

    String name;
    String[] cards = new String[9];
    Queue queue = new Queue();

    Player(String name) {
        this.name = name;
    }

    void receiveCard(int index, String card) {
        cards[index] = card;
    }

    void sortCards() {

        for (int i = 0; i < cards.length - 1; i++) {

            for (int j = i + 1; j < cards.length; j++) {

                if (getRankValue(cards[i]) >
                        getRankValue(cards[j])) {

                    String temp = cards[i];
                    cards[i] = cards[j];
                    cards[j] = temp;
                }
            }
        }

        for (String card : cards) {
            queue.enqueue(card);
        }
    }

    int getRankValue(String card) {

        String rank = card.split(" ")[0];

        switch (rank) {
            case "2": return 2;
            case "3": return 3;
            case "4": return 4;
            case "5": return 5;
            case "6": return 6;
            case "7": return 7;
            case "8": return 8;
            case "9": return 9;
            case "10": return 10;
            case "Jack": return 11;
            case "Queen": return 12;
            case "King": return 13;
            case "Ace": return 14;
        }

        return 0;
    }

    void displayCards() {

        System.out.println("\n" + name + " Cards:");

        queue.display();
    }
}

public class DeckOfCardsQueue {

    public static void main(String[] args) {

        String[] suits = {
                "Clubs", "Diamonds",
                "Hearts", "Spades"
        };

        String[] ranks = {
                "2", "3", "4", "5", "6", "7",
                "8", "9", "10", "Jack",
                "Queen", "King", "Ace"
        };

        String[] deck = new String[52];

        int index = 0;

        // Create Deck
        for (String suit : suits) {
            for (String rank : ranks) {
                deck[index++] = rank + " of " + suit;
            }
        }

        // Shuffle
        Random random = new Random();

        for (int i = 0; i < deck.length; i++) {

            int r = random.nextInt(52);

            String temp = deck[i];
            deck[i] = deck[r];
            deck[r] = temp;
        }

        // Create Players
        Player[] players = {
                new Player("Player 1"),
                new Player("Player 2"),
                new Player("Player 3"),
                new Player("Player 4")
        };

        // Distribute Cards
        index = 0;

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 9; j++) {

                players[i].receiveCard(j, deck[index++]);
            }

            players[i].sortCards();
        }

        // Display
        for (Player p : players) {
            p.displayCards();
        }
    }
}