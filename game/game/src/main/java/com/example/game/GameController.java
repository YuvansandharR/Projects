package com.example.game;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class GameController {

    @Autowired
    private GameService gameService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "Welcome to the game\nCan you guess What I am thinking !! Try to Find it\nI will pick the number between 1 to 100, you guess it !!");
        return "index";
    }

    @PostMapping("/guess")
    public String guess(@RequestParam int guess, Model model) {
        String message = gameService.checkGuess(guess);
        model.addAttribute("message", message);
        return "index";
    }
}
