package blackjack;

import java.util.Arrays;
import java.util.Scanner;

public class GameStart {
    public static void main(String[] args) {
        CardDeck cd = new CardDeck();
        Gamer gamer = new Gamer();
        Dealer dealer = new Dealer();
        Scanner scanner = new Scanner(System.in);

        // 딜러와 게이머는 순차적으로 카드를 하나씩 뽑아 각자 2개의 카드를 소지한다.

        gamer.receiveCard(cd.draw());
        dealer.receiveCard(cd.draw());
        gamer.receiveCard(cd.draw());
        dealer.receiveCard(cd.draw());

        // 딜러가 가지고 있는 카드의 점수가 16점 이하면 카드 한장을 더 소지한다.
        if(dealer.needMoreCard()) {
            dealer.receiveCard(cd.draw());
        }
        gamer.showYourCards();

        // 게이머에게 카드를 더 받을지 물어본다.
        while(true) {
            System.out.println("카드를 뽑으시겠습니까? y or n");
            String resolve = scanner.nextLine();
            if(resolve.equals("y")) {
                gamer.receiveCard(cd.draw());
                gamer.showYourCards();
            } else if(resolve.equals("n")){
                break;
            }
        }

        dealer.showYourCards();
        gamer.showYourCards();
        Rule.whoIsWinner(dealer,gamer);
    }
}
