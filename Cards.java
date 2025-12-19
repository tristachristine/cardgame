// Program by: trista.yaskus@malad.us
// Created for: Software and Programming Dev 1

public class Cards {

    private String suit;
    private String rank;
    private int number;

    public Cards(String suit, String rank, int number) {
        this.suit = suit;
        this.rank = rank;
        this.number = number;

    }

    public int getNumber() {
        return number;

    }

    @Override
    public String toString() {
        return rank + " of " + suit;
    }

}