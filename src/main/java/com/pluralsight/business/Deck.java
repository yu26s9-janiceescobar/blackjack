package com.pluralsight.business;

import java.util.ArrayList;
import java.util.Collections;

public class Deck {
    private ArrayList<Card> cards;

    public Deck(ArrayList<Card> cards){
        String[] suits = {"Spades", "Hearts", "Clubs", "Diamonds"};
        String[] values = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};

        for (String s : suits){
            for (String v : values){
                Card card = new Card(v, s);
                cards.add(card);
            }
        }

    }
    public void shuffleDeck(){
        Collections.shuffle(cards);
    }

    public Card dealFrom(){
        if (getSize() > 0){
            Card card = cards.getFirst();
            cards.remove(card);
            return card;
        }
        return null;
    }
    public int getSize(){
        return cards.size();
    }
}
