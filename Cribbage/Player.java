package Cribbage;

import java.util.Collections;

public class Player {
    private MyDoubleLinkedList<Card> hand = new MyDoubleLinkedList<>();
    private int points = 0;
    private int count;
    private boolean turn = false;
    private Card[][] visited_fifteen = new Card[4][]; 

    public void dealHand(Card card){
        hand.add(card);
    }
    public MyDoubleLinkedList<Card> getHand(){
        return hand;
    }

    public int getPoints() {
        return this.points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int count) {
        this.count = count;
    }
    public void setHand(MyDoubleLinkedList<Card> hand) {
        this.hand = hand;
    }

    public boolean isTurn() {
        return this.turn;
    }

    public boolean getTurn() {
        return this.turn;
    }

    public void setTurn(boolean turn) {
        this.turn = turn;
    }
    
    public void sortHand(){
        Collections.sort(hand, new cardSorter());
    }

    public void clearHand(){
        hand.clear();
    }

    public int determine_fifteeen(){

    }
}
