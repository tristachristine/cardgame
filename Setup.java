// Program by: trista.yaskus@malad.us
// Created for: Software and Programming Dev 1

public class Setup {
    public static void main(String[] args) {

        // Create and shuffle a new deck
        Deck deck = new Deck();
        deck.shuffle();

        Players p1 = new Players("Player 1");
        Players p2 = new Players("Player 2");

        // Deal cards to each player
        for (int i = 0; i < 26; i++) {
            p1.takeCard(deck.deal());
            p2.takeCard(deck.deal());
        }

        System.out.println("Loading game... tip: play the highest card to win!");

        // Setup for rounds played
        int round = 1;
        while (p1.hasCards() && p2.hasCards()) {
            Cards c1 = p1.playCard();
            Cards c2 = p2.playCard();

            // Narrates how the game is progressing
            System.out.println(
                    "Round " + round + ": " + p1.getName() + " plays " + c1 + ", " + p2.getName() + " plays " + c2
                            + ".");

            // Determine winners for each round
            if (c1.getNumber() > c2.getNumber()) {
                System.out.println(p1.getName() + " wins this round!");
                p1.takeCard(c1);
                p1.takeCard(c2);
            } else if (c2.getNumber() > c1.getNumber()) {
                System.out.println(p2.getName() + " wins this round!");
                p2.takeCard(c1);
                p2.takeCard(c2);
            }

            // Continues playing rounds
            round++;
            // Limit the game to only five rounds (I learned the hard way that this is
            // important...)
            if (round > 5)
                break;
        }

        // Determine game winner
        if (p1.handSize() > p2.handSize()) {
            System.out.println(p1.getName() + " wins the game! Congratulations!");
        } else {
            System.out.println(p2.getName() + " wins the game! Congratulations!");
        }
    }
}