package com.casino.blackjack;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class BlackjackService {
    private BlackjackGame game;
    private Map<String, Player> playerMap = new HashMap<>();

    public Map<String, Object> startGame(List<String> playerNames) {
        game = new BlackjackGame(playerNames);
        game.startGame();
        playerMap.clear();
        for (Player p : game.getPlayers()) {
            playerMap.put(p.getName(), p);
        }
        return getGameState();
    }

    public Map<String, Object> hit(String playerName) {
        if (game == null || !playerMap.containsKey(playerName)) {
            throw new IllegalArgumentException("Game not started or player not found");
        }
        Player player = playerMap.get(playerName);
        game.playerHit(player);
        return getGameState();
    }

    public Map<String, Object> stand(String playerName) {
        if (game == null || !playerMap.containsKey(playerName)) {
            throw new IllegalArgumentException("Game not started or player not found");
        }
        Player player = playerMap.get(playerName);
        game.playerStand(player);
        return getGameState();
    }

    public Map<String, Object> getState() {
        if (game == null) {
            throw new IllegalStateException("Game not started");
        }
        return getGameState();
    }

    private Map<String, Object> getGameState() {
        Map<String, Object> state = new HashMap<>();
        List<Map<String, Object>> players = new ArrayList<>();
        for (Player p : game.getPlayers()) {
            Map<String, Object> playerInfo = new HashMap<>();
            playerInfo.put("name", p.getName());
            playerInfo.put("hand", p.getHand());
            playerInfo.put("score", p.getScore());
            playerInfo.put("standing", p.isStanding());
            playerInfo.put("result", game.getResult(p));
            players.add(playerInfo);
        }
        Map<String, Object> dealerInfo = new HashMap<>();
        dealerInfo.put("name", game.getDealer().getName());
        dealerInfo.put("hand", game.getDealer().getHand());
        dealerInfo.put("score", game.getDealer().getScore());
        dealerInfo.put("standing", game.getDealer().isStanding());
        state.put("players", players);
        state.put("dealer", dealerInfo);
        return state;
    }
}
