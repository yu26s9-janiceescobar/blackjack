package com.pluralsight.business;

import java.util.ArrayList;

public class Hand {
    private final ArrayList<Card> cards;

    public Hand(){
        cards = new ArrayList<>();
    }

    public void dealInto(Card card){
        cards.add(card);
    }
    public int getSize(){
        return cards.size();
    }
    public int getValue(){
        int points = 0;
        for (Card card: cards){
            card.flip();
            points += card.getPointValue();
            card.flip();
        }
        return points;
    }
}
