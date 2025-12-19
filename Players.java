// Program by: trista.yaskus@malad.us
// Created for: Software and Programming Dev 1

import java.util.ArrayList;
import java.util.List;

public class Players {
    private String name;
    private List<Cards> hand;

    public Players(String name) {
        this.name = name;
        this.hand = new ArrayList<>();
    }

    // Gives player a card
    public void takeCard(Cards card) {
        hand.add(card);
    }

    // Has player play a card (prevents playing when player does not have a card)
    public Cards playCard() {
        if (hand.isEmpty())
            return null;
        return hand.remove(0);
    }

    public boolean hasCards() {
        return !hand.isEmpty();
    }

    public String getName() {
        return name;
    }

    public int handSize() {
        return hand.size();
    }
}