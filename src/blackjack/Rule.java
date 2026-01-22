package blackjack;

public class Rule {
    public static void whoIsWinner(Dealer dealer, Gamer gamer){
        int dealerScore = calcScore(dealer.openCard());
        int gamerScore = calcScore(gamer.openCard());
        /*
        둘의 점수가 같다 > 무승부
        둘 다 21점 초과 > 무승부
         */
        if( (dealerScore>21 && gamerScore >21) || dealerScore == gamerScore) {
            System.out.println("무승부");
        } else if(dealerScore>21 && gamerScore<=21) {
            System.out.println("게이머 승");
        } else if(gamerScore>21 && dealerScore<=21) {
            System.out.println("딜러 승");
        } else if(gamerScore > dealerScore) {
            System.out.println("게이머 승");
        } else if(dealerScore > gamerScore) {
            System.out.println("딜러 승");
        }

    }
    public static int calcScore(Card[] cards){
        int totalScore = 0;
        for(Card card : cards) {
            String denomination = card.getDenomination();
            //switch 표현식
            int score = switch(denomination) {
                case "A" -> 1;
                case "J", "Q", "K" -> 10;
                default -> Integer.parseInt(denomination);
            };
            totalScore += score;
        }
        return totalScore;
        //        int sum = 0;
//        for(Card b : receivedCards) {
//            if(b.getDenomination() == "A") {
//                sum += 1;
//            } else if (b.getDenomination() == "J" || b.getDenomination() == "Q"
//            || b.getDenomination() == "K") {
//                sum += 10;
//            } else {
//                sum+= Integer.parseInt(b.getDenomination());
//            }
//        }
//        return sum;
    }
}
