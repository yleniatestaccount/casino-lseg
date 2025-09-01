package com.casino.blackjack;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/blackjack")
public class BlackjackController {
    private final BlackjackService blackjackService;

    @Autowired
    public BlackjackController(BlackjackService blackjackService) {
        this.blackjackService = blackjackService;
    }

    @PostMapping("/start")
    public ResponseEntity<?> startGame(@RequestBody Map<String, List<String>> request) {
        try {
            List<String> playerNames = request.getOrDefault("players", List.of("Player1"));
            return ResponseEntity.ok(blackjackService.startGame(playerNames));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/hit/{playerName}")
    public ResponseEntity<?> hit(@PathVariable String playerName) {
        try {
            return ResponseEntity.ok(blackjackService.hit(playerName));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/stand/{playerName}")
    public ResponseEntity<?> stand(@PathVariable String playerName) {
        try {
            return ResponseEntity.ok(blackjackService.stand(playerName));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/state")
    public ResponseEntity<?> getState() {
        try {
            return ResponseEntity.ok(blackjackService.getState());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
