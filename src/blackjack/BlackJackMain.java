package blackjack;

import java.util.Arrays;

public class BlackJackMain {
    public static void main(String[] args) {
        CardDeck cd = new CardDeck();
        Card[] cards = cd.getCards();

        for (int i = 0; i <cards.length; i++) {
            System.out.println((i+1) + " : " + cards[i]);
        }
    }
}
