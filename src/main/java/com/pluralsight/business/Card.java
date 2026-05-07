package com.pluralsight.business;

public class Card {
    private String suit;
    private boolean faceUp;
    private String value;

    public Card(String value, String suit){
        this.value = value;
        this.faceUp = false;
        this.suit = suit;
    }

    public boolean flip(){
        return (faceUp = !faceUp);
    }
    public boolean isFaceUp(){
        return faceUp;
    }
    public String getValue(){
        return faceUp ? value : "#";
    }
    public int getPointValue(){
        if (isFaceUp()){
            String val = getValue();
            return switch (val) {
                case "A" -> 11;
                case "J", "Q", "K" -> 10;
                default -> Integer.parseInt(val);
            };
        }else{
            return 0;
        }
    }





}
