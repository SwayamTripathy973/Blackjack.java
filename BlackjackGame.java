import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class BlackjackGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        System.out.println("Welcome to Console Blackjack!");

        while (playAgain) {
            playRound(scanner);

            System.out.print("\nDo you want to play again? (y/n): ");
            String input = scanner.nextLine().toLowerCase();
            if (!input.equals("y")) {
                playAgain = false;
            }
        }
        System.out.println("Thanks for playing!");
        scanner.close();
    }

    public static void playRound(Scanner scanner) {
        ArrayList<String> deck = createDeck();
        Collections.shuffle(deck);

        ArrayList<String> playerHand = new ArrayList<>();
        ArrayList<String> dealerHand = new ArrayList<>();

        playerHand.add(drawCard(deck));
        dealerHand.add(drawCard(deck));
        playerHand.add(drawCard(deck));
        dealerHand.add(drawCard(deck));

        System.out.println("\n--- New Round ---");
        System.out.println("Dealer shows: [" + dealerHand.get(0) + "] and [HIDDEN]");
        System.out.println("Your hand: " + playerHand + " (Value: " + calculateHandValue(playerHand) + ")");

        boolean playerBusted = false;
        while (true) {
            System.out.print("Type 'hit' to draw or 'stand' to hold: ");
            String action = scanner.nextLine().toLowerCase();

            if (action.equals("hit")) {
                String newCard = drawCard(deck);
                playerHand.add(newCard);
                System.out.println("You drew: " + newCard);
                int value = calculateHandValue(playerHand);
                System.out.println("Your hand: " + playerHand + " (Value: " + value + ")");

                if (value > 21) {
                    System.out.println("You Busted! (Over 21)");
                    playerBusted = true;
                    break;
                }
            } else if (action.equals("stand")) {
                break;
            } else {
                System.out.println("Invalid command. Please type 'hit' or 'stand'.");
            }
        }

        if (!playerBusted) {
            System.out.println("\nDealer reveals hidden card: " + dealerHand.get(1));
            System.out.println("Dealer's hand: " + dealerHand + " (Value: " + calculateHandValue(dealerHand) + ")");

            while (calculateHandValue(dealerHand) < 17) {
                String newCard = drawCard(deck);
                dealerHand.add(newCard);
                System.out.println("Dealer hits and draws: " + newCard);
            }
            System.out.println("Dealer finishes with: " + calculateHandValue(dealerHand));
        }

        determineWinner(playerHand, dealerHand, playerBusted);
    }

    public static ArrayList<String> createDeck() {
        String[] suits = {"♥", "♦", "♣", "♠"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
        ArrayList<String> deck = new ArrayList<>();

        for (String suit : suits) {
            for (String rank : ranks) {
                deck.add(rank + suit);
            }
        }
        return deck;
    }

    public static String drawCard(ArrayList<String> deck) {
        return deck.remove(0);
    }

    public static int calculateHandValue(ArrayList<String> hand) {
        int value = 0;
        int aceCount = 0;

        for (String card : hand) {
            String rank = card.substring(0, card.length() - 1);
            
            if (rank.equals("J") || rank.equals("Q") || rank.equals("K") || rank.equals("10")) {
                value += 10;
            } else if (rank.equals("A")) {
                value += 11;
                aceCount++;
            } else {
                value += Integer.parseInt(rank);
            }
        }

        while (value > 21 && aceCount > 0) {
            value -= 10;
            aceCount--;
        }

        return value;
    }

    public static void determineWinner(ArrayList<String> player, ArrayList<String> dealer, boolean playerBusted) {
        int playerVal = calculateHandValue(player);
        int dealerVal = calculateHandValue(dealer);

        System.out.println("\n--- Result ---");
        if (playerBusted) {
            System.out.println("You lost! (Bust)");
        } else if (dealerVal > 21) {
            System.out.println("Dealer Busted! You win!");
        } else if (playerVal > dealerVal) {
            System.out.println("You win! (" + playerVal + " vs " + dealerVal + ")");
        } else if (playerVal < dealerVal) {
            System.out.println("Dealer wins. (" + dealerVal + " vs " + playerVal + ")");
        } else {
            System.out.println("It's a tie (Push)!");
        }
    }
}
