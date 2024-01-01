package Cribbage;

import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        String inputHolder;
        Player Player_1 = new Player();
        Player Player_2 = new Player();
        Deck deck = new Deck();
        Deck crib = new Deck(1);
        Scanner input = new Scanner(System.in);
        PointCalc playerOneCalc = new PointCalc();
        PointCalc playerTwoCalc = new PointCalc();
        int winCondition = 130;

        System.out.println("Lets Play Cribbage!");

        double firstPlayer = Math.random();

        if (firstPlayer > 0){
            Player_1.setTurn(true);
        }else if (firstPlayer == .5){
            Player_2.setTurn(true);
        }
        MyDoubleLinkedList<Card> testHand = new MyDoubleLinkedList<>();
        testHand.add(new Card(1, 0));
        testHand.add(new Card(2, 0));
        testHand.add(new Card(4, 0));
        testHand.add(new Card(4, 1));
        testHand.add(new Card(4, 2));
        testHand.add(new Card(9, 3));
        while (Player_1.getPoints() != winCondition && Player_2.getPoints() != winCondition){
            // for (int i = 0; i < 6; i++) {
            //     Player_1.dealHand(deck.dealCard());
            //     Player_2.dealHand(deck.dealCard());
            // }
            Player_1.sortHand();
            // Player_2.sortHand();

            Player_1.setHand(testHand);

            if (Player_1.getTurn() == true){
                System.out.println("Player 1 press (1) to view cards");
                inputHolder = input.next();
                if (inputHolder.equals("1")){
                    for (Card card : Player_1.getHand()) {
                        System.out.println( Player_1.getHand().indexOf(card)+1 + ": " + card);
                    }
                }
                System.out.println("Select Cards to add to crib");
                System.out.println("Card 1:");
                Card Player1CribCard1 = Player_1.getHand().get(input.nextInt()-1);
                System.out.println(Player1CribCard1);
                crib.cards.add(Player1CribCard1);
                System.out.println("Card 2:");
                Card Player1CribCard2 = Player_1.getHand().get(input.nextInt()-1);
                System.out.println(Player1CribCard2);
                crib.cards.add(Player1CribCard2);
                Player_1.getHand().remove(Player1CribCard1);
                Player_1.getHand().remove(Player1CribCard2);
                for (Card card : Player_1.getHand()) {
                    System.out.println(Player_1.getHand().indexOf(card)+1 + ": " + card);
                }
                playerOneCalc.setHand(Player_1.getHand());
                Player_1.addPoints(playerOneCalc.checkPoints());
                System.out.println(Player_1.getPoints());

                System.out.println("Player 2 press (1) to view cards");
                inputHolder = input.next();
                if (inputHolder.equals("1")){
                    for (Card card : Player_2.getHand()) {
                        System.out.println(card);
                    }
                }
                System.out.println("Select Cards to add to crib");
                System.out.println("Card 1:");
                Card Player2CribCard1 = Player_2.getHand().get(input.nextInt()-1);
                System.out.println(Player2CribCard1);
                crib.cards.add(Player2CribCard1);
                Player_2.getHand().remove(Player2CribCard1);
                System.out.println("Card 2:");
                Card Player2CribCard2 = Player_2.getHand().get(input.nextInt()-1);
                System.out.println(Player2CribCard2);
                crib.cards.add(Player2CribCard2);
                Player_2.getHand().remove(Player2CribCard2);
                Player_1.setTurn(false);
                Player_2.setTurn(true);

            }else if (Player_2.getTurn() == true){

                System.out.println("Player 2 press (1) to view cards");
                inputHolder = input.next();
                if (inputHolder.equals("1")){
                    for (Card card : Player_2.getHand()) {
                        System.out.println(card);
                    }
                }
                System.out.println("Select Cards to add to crib");
                System.out.println("Card 1:");
                Card Player2CribCard1 = Player_2.getHand().get(input.nextInt());
                System.out.println(Player2CribCard1);
                crib.cards.add(Player2CribCard1);
                Player_2.getHand().remove(Player2CribCard1);
                System.out.println("Card 2:");
                Card Player2CribCard2 = Player_2.getHand().get(input.nextInt());
                System.out.println(Player2CribCard2);
                crib.cards.add(Player2CribCard2);
                Player_2.getHand().remove(Player2CribCard2);

                System.out.println("Player 1 press (1) to view cards");
                inputHolder = input.next();
                if (inputHolder.equals("1")){
                    for (Card card : Player_1.getHand()) {
                        System.out.println(card);
                    }
                }
                System.out.println("Select Cards to add to crib");
                System.out.println("Card 1:");
                Card Player1CribCard1 = Player_1.getHand().get(input.nextInt());
                System.out.println(Player1CribCard1);
                crib.cards.add(Player1CribCard1);
                Player_1.getHand().remove(Player1CribCard1);
                System.out.println("Card 2:");
                Card Player1CribCard2 = Player_1.getHand().get(input.nextInt());
                System.out.println(Player1CribCard2);
                crib.cards.add(Player1CribCard2);
                Player_1.getHand().remove(Player1CribCard2);

                Player_2.setTurn(false);
                Player_1.setTurn(true);                        
            }
            Player_1.clearHand();
            Player_2.clearHand();
            deck = deck.resetDeck();
        }
        input.close();
    }  
}
