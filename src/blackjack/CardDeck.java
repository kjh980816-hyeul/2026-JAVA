package blackjack;

// 카드통
public class CardDeck {
    // Card 객체 주소값 52개를 담을 수 있어야 합니다.

    private Card[] cards = new Card[52];
    private int drawIdx = 0; // 외부로 준 카드 번호

    // CardDeck을 기본생성자로 호출만 하여도
    // Card객체 52개를 생성하여 cards가 가리키는
    // 배열에 순차적으로 저장(대입)한다.
    // 가능하면 무늬별로 다른 denomination값이
    // 저장되었으면 한다.

    public CardDeck(){
        init();
        shuffle(); // 카드 섞기

    }
    public void print() {
        for(int i = 0; i<cards.length; i++) {
            Card c = cards[i];
            if(c == null) {
                System.out.println("null");
            } else {
                System.out.printf("%s = %s\n", c.getPattern(), c.getDenomination());
            }
        }
    }

    private void init(){
        String pattern = "";
        String denomination = "";
        int a = 0;
        for (int i = 0; i < 4; i++) {
            if(i == 0) {
                pattern = "스페이드";
            } else if( i == 1) {
                pattern = "하트";
            } else if(i == 2) {
                pattern = "클로버";
            } else {
                pattern = "다이아";
            }
            for (int k = 1; k < 14; k++) {
                if(k==1) {
                    denomination = "A";
                } else if(k <11) {
                    denomination = Integer.toString(k);
                } else if(k == 11){
                    denomination = "J";
                } else if(k == 12) {
                    denomination = "Q";
                } else if(k == 13) {
                    denomination = "K";
                }
                cards[a] = new Card(pattern, denomination);
                a++;
            }
        }
//            for(int i = 0 ; i<cards.length ; i++) {
//                Card c = cards[i];
//                System.out.printf("%s - %s\n", c.getPattern(), c.getDenomination());
//            }
    }

    private void shuffle() {
        for(int i = 0 ; i < cards.length ; i++ ) {
            int randomIDX = (int)(Math.random()*cards.length);
            Card temp = cards[i];
            cards[i] = cards[randomIDX];
            cards[randomIDX] = temp;


        }
    }


    public Card draw(){
        if(drawIdx > 51) {return null;}
        Card c1 = cards[drawIdx];
        cards[drawIdx] = null;
        drawIdx++;

        return c1;
    }
}
