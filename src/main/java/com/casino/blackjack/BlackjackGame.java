package com.casino.blackjack;

import java.util.ArrayList;
import java.util.List;

public class BlackjackGame {
    private final Deck deck;
    private final Player dealer;
    private final List<Player> players;

    public BlackjackGame(List<String> playerNames) {
        deck = new Deck();
        dealer = new Player("Dealer");
        players = new ArrayList<>();
        for (String name : playerNames) {
            players.add(new Player(name));
        }
    }

    public void startGame() {
        deck.shuffle();
        dealer.reset();
        for (Player player : players) {
            player.reset();
            player.hit(deck.dealCard());
            player.hit(deck.dealCard());
        }
        dealer.hit(deck.dealCard());
        dealer.hit(deck.dealCard());
    }

    public void playerHit(Player player) {
        if (!player.isStanding()) {
            player.hit(deck.dealCard());
        }
    }

    public void playerStand(Player player) {
        player.stand();
    }

    public void dealerPlay() {
        while (dealer.getScore() < 17) {
            dealer.hit(deck.dealCard());
        }
        dealer.stand();
    }

    public Player getDealer() { return dealer; }
    public List<Player> getPlayers() { return players; }

    public String getResult(Player player) {
        int playerScore = player.getScore();
        int dealerScore = dealer.getScore();
        if (playerScore > 21) return "Bust";
        if (dealerScore > 21) return "Dealer busts, you win!";
        if (playerScore > dealerScore) return "You win!";
        if (playerScore < dealerScore) return "Dealer wins.";
        return "Push";
    }
}
