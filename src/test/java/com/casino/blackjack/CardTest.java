package com.casino.blackjack;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CardTest {
    @Test
    public void testCardCreation() {
        Card card = new Card(Suit.HEARTS, Rank.ACE);
        assertEquals(Suit.HEARTS, card.getSuit());
        assertEquals(Rank.ACE, card.getRank());
        assertEquals(11, card.getValue());
    }

    @Test
    public void testRankValues() {
        assertEquals(2, Rank.TWO.getValue());
        assertEquals(10, Rank.KING.getValue());
        assertEquals(11, Rank.ACE.getValue());
    }

    @Test
    public void testToString() {
        Card card = new Card(Suit.SPADES, Rank.JACK);
        assertEquals("JACK of SPADES", card.toString());
    }
}
