package Cribbage;
import java.util.ArrayList;

class PointCalc{
    MyDoubleLinkedList<Card> hand;
    
    public PointCalc(){
     
    }
    public PointCalc(MyDoubleLinkedList<Card> hand){
        this.hand = hand;
        this.hand = hand;
    }
    public void setHand(MyDoubleLinkedList<Card> hand){
        this.hand = hand;
    }

    private ArrayList<MyDoubleLinkedList<Card>> recurseCombinations(MyDoubleLinkedList<Card> array){
        ArrayList<MyDoubleLinkedList<Card>> withoutFirst= new ArrayList<>();
        ArrayList<MyDoubleLinkedList<Card>> withFirst = new ArrayList<>();

        if (array.isEmpty()){
            ArrayList<MyDoubleLinkedList<Card>> finalCase = new ArrayList<>();
            finalCase.add(new MyDoubleLinkedList<>());
            return finalCase;
        }

        MyDoubleLinkedList<Card> holderArray = array;
        Card first = holderArray.get(0);
        MyDoubleLinkedList<Card> rest = new MyDoubleLinkedList<Card>();
        rest.addAll(holderArray);
        rest.removeFirst();
        withoutFirst.addAll(recurseCombinations(rest)); 

        for (MyDoubleLinkedList<Card> missingFirst : withoutFirst){
            MyDoubleLinkedList<Card> missingFirstDup = new MyDoubleLinkedList<Card>();
            missingFirstDup.addAll(missingFirst);
            missingFirstDup.add(first);
            withFirst.add(missingFirstDup);
        }

        withoutFirst.addAll(withFirst);
        return withoutFirst;
    }
    public int checkPoints(){
        ArrayList<MyDoubleLinkedList<Card>> allCombinations = recurseCombinations(hand);
        int runningTotal = 0;
        int pointsReturned = 0;
        Card prevCard = null;
        int runCounter = 0;
        for (MyDoubleLinkedList<Card> combination : allCombinations) {
            for (Card singleCard: combination) {
                runningTotal += singleCard.pointValue(); 
            }
            if (runningTotal == 15){
                pointsReturned += 2;
            }
            runningTotal = 0;
        }
        for (MyDoubleLinkedList<Card> combination : allCombinations) {
            if (combination.size() == 2 && combination.get(0).pointValue() == combination.get(1).pointValue()){
                pointsReturned += 2;
            }
        }
        for (Card card : allCombinations.get(15)){
            if (prevCard == null){
                prevCard = card;
                continue;
            }else if(card.cardSuit == prevCard.cardSuit && card.cardIndex == prevCard.cardIndex-1){
                runCounter += 1;
            }
            prevCard = card;
        }
        if (runCounter > 1){
            pointsReturned += runCounter+1;
        }
  
        return pointsReturned;
    }
}