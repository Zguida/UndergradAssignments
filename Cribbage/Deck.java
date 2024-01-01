package Cribbage;

public class Deck{
    MyDoubleLinkedList<Card> cards = new MyDoubleLinkedList<>();
    
    //assigns index and suit for a standard 52 card deck
    public Deck(){
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 13; j++) {
                cards.add(new Card(j, i));
            }
        }
        this.shuffle();
    }
    public Deck(int i){ 
    }
    //creates a subdeck
	public MyDoubleLinkedList<Card> subdeck(int fromIndex, int toIndex){
        return cards.subList(fromIndex, toIndex);
	}
    //Deals a card from the deck
    public Card dealCard(){
        Card holder = cards.get((int) Math.random()*cards.size());
        cards.remove(holder);
        return holder;
    }
    //resets deck to full
    public Deck resetDeck(){
        Deck deck = new Deck();
        return deck;
    }
    //WIP not random enough
    public void shuffle(){
        for (int i = 0; i <= (cards.size()/2); i++) {
            Card temp = cards.get(i);
            int swap = (int)(Math.random()*52);
            cards.set(i, cards.get(swap));
            cards.set(swap, temp);
        }
    }
    public MyDoubleLinkedList<Card> getDeck() {
        return cards;
    }

}