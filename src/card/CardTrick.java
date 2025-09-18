package card;

import java.util.Random;
import java.util.Scanner;

/**
 * A class that fills a magic hand of 7 cards with random Card Objects
 * and then asks the user to pick a card and searches the array of cards
 * for the match to the user's card. To be used as starting code in ICE 1
 * 
 * Modifier: Gurpreet Singh
 * Student Number: 991812519
 * Date: 2025-09-18
 * 
 * @author srinivsi
 */
public class CardTrick {
    
    public static void main(String[] args) {
        Card[] magicHand = new Card[7];
        Random rand = new Random();

        // Fill array with random cards
        for (int i = 0; i < magicHand.length; i++) {
            Card c = new Card();
            c.setValue(rand.nextInt(13) + 1); // values 1–13
            c.setSuit(Card.SUITS[rand.nextInt(4)]); // pick random suit
            magicHand[i] = c;
        }

        // Ask the user for a card
        Scanner input = new Scanner(System.in);
        System.out.print("Pick a card value (1–13): ");
        int value = input.nextInt();
        System.out.print("Pick a suit (Hearts, Diamonds, Spades, Clubs): ");
        String suit = input.next();

        Card userCard = new Card();
        userCard.setValue(value);
        userCard.setSuit(suit);

        // Search for user’s card in magic hand
        boolean found = false;
        for (Card c : magicHand) {
            if (c.getValue() == userCard.getValue() && c.getSuit().equalsIgnoreCase(userCard.getSuit())) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Your card is in the magic hand!");
        } else {
            System.out.println("Sorry, your card is not in the magic hand.");
        }

        // Lucky card (hard-coded)
        Card luckyCard = new Card();
        luckyCard.setValue(7);
        luckyCard.setSuit("Hearts");

        boolean luckyFound = false;
        for (Card c : magicHand) {
            if (c.getValue() == luckyCard.getValue() && c.getSuit().equalsIgnoreCase(luckyCard.getSuit())) {
                luckyFound = true;
                break;
            }
        }

        if (luckyFound) {
            System.out.println("Lucky card (" + luckyCard.getValue() + " of " + luckyCard.getSuit() + ") found! 🎉");
        } else {
            System.out.println("Lucky card not found. Better luck next time!");
        }
    }
}
