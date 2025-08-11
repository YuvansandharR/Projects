package com.example.game;

import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class GameService {
    private int num;
    private int attempts;

    public GameService() {
        resetGame();
    }

    public String checkGuess(int guess) {
        attempts++;
        if (guess > num) {
            return "Too high !! Try Again";
        } else if (guess < num) {
            return "Too low!! Try Again";
        } else {
            String message = "You guessed it right with " + attempts + " attempts";
            resetGame();
            return message;
        }
    }

    public void resetGame() {
        num = new Random().nextInt(100) + 1;
        attempts = 0;
    }
}
