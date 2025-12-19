// Program by: trista.yaskus@malad.us
// Created for: Software and Programming Dev 1

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private List<Cards> cards;

    public Deck() {
        cards = new ArrayList<>();
        // Determine the value of each card type
        String[] suits = { "Diamonds", "Hearts", "Clubs", "Spades" };
        String[] ranks = { "Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King" };
        int[] values = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13 };

        for (int i = 0; i < suits.length; i++) {
            for (int j = 0; j < ranks.length; j++) {
                cards.add(new Cards(suits[i], ranks[j], values[j]));
            }
        }
    }

    // Adds a way to shuffle the cards
    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Cards deal() {
        if (cards.isEmpty())
            return null;
        return cards.remove(0);
    }
}