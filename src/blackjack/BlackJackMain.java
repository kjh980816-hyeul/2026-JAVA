package blackjack;

public class BlackJackMain {
    public static void main(String[] args) {
        System.out.println("------최초------");
        CardDeck cd = new CardDeck();
        Gamer gamer = new Gamer();
        Dealer dealer = new Dealer();

        gamer.receiveCard(cd.draw());
        gamer.receiveCard(cd.draw());
        dealer.receiveCard(cd.draw());
        dealer.receiveCard(cd.draw());

        //카드 받는게 종료.
        Rule.whoIsWinner(dealer,gamer);

        Card[] gamerCards = gamer.openCard();
        for(int i = 0; i<gamerCards.length; i++) {
            System.out.println(gamerCards[i]);
        }
    }
}
