package Cribbage;

import java.util.Comparator;

public class Card implements Comparable<Card>{
    final String[] INDEX  = {"Ace","2","3","4","5","6","7","8","9","10","Jack","Queen","King"};
    final String[] SUIT = {"Spade", "Heart", "Diamond", "Club"};

    int cardIndex;
    int cardSuit;

    public Card(int index, int suit){
        this.cardIndex = index;
        this.cardSuit = suit;
    }
    public String getCardIndex() {
        return INDEX[cardIndex];
    }
    public String getCardSuit() {
        return SUIT[cardSuit];
    }
    public void setCardSuit(int cardSuit) {
        this.cardSuit = cardSuit;
    }
    public void setCardIndex(int cardIndex) {
        this.cardIndex = cardIndex;
    }
    public int compareTo(Card card){
        if (card.cardIndex < cardIndex){
            return (card.cardSuit == cardSuit) ? -1 : 0;
        }else if (card.cardIndex > cardIndex){
            return (card.cardSuit == cardSuit) ? 1: 0;
        }
        return (card.cardSuit > cardSuit) ? 1 : (card.cardSuit < cardSuit) ? -1 : 0;
    }
    public String toString(){
        return String.format("%s of %ss", getCardIndex(), getCardSuit()); 
    }
    public int pointValue(){
        if (cardIndex > 9 && !(cardIndex > 13)){
            return 10;
        }else{
            return cardIndex + 1;
        }
    }
}
class cardSorter implements Comparator<Card>{
    @Override
    public int compare(Card card1, Card card2){
        int suitCompare = ((Integer)card1.cardSuit).compareTo(card2.cardSuit);

        int indexCompare = ((Integer)card1.cardIndex).compareTo(card2.cardIndex);

        return (suitCompare == 0) ? indexCompare: suitCompare;
    }
}
