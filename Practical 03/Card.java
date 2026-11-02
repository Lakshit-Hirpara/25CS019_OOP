import java.util.Objects;

public class Card {
    private final String rank;
    private final String suit;

    public Card(String rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }

    @Override
    public String toString() {
        return rank + " of " + suit;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Card card)) {
            return false;
        }
        return rank.equals(card.rank) && suit.equals(card.suit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rank, suit);
    }

    public static void main(String[] args) {
        Card[] cards = {
            new Card("King", "Hearts"),
            new Card("Ace", "Spades"),
            new Card("Queen", "Clubs"),
            new Card("Ace", "Spades")
        };
        for (int index = 0; index < cards.length; index++) {
            for (int previous = 0; previous < index; previous++) {
                if (cards[index].equals(cards[previous])) {
                    System.out.println("Duplicate found: " + cards[index]);
                    return;
                }
            }
        }
    }
}