package com.casino.blackjack;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private final String name;
    private final List<Card> hand = new ArrayList<>();
    private boolean standing = false;

    public Player(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public List<Card> getHand() { return hand; }
    public boolean isStanding() { return standing; }

    public void hit(Card card) {
        if (!standing) {
            hand.add(card);
        }
    }

    public void stand() {
        standing = true;
    }

    public int getScore() {
        int score = 0;
        int aces = 0;
        for (Card card : hand) {
            score += card.getValue();
            if (card.getRank() == Rank.ACE) aces++;
        }
        while (score > 21 && aces > 0) {
            score -= 10;
            aces--;
        }
        return score;
    }

    public void reset() {
        hand.clear();
        standing = false;
    }
}
