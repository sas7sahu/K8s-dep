package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.example.demo.Service.GameService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


@Controller
public class GameController {
	@Autowired
	private GameService gs;
	
	@GetMapping("/")
	public String home() {
		return "index";
	}
	@GetMapping("/game")
	public String playGame(Model m) {
		m.addAttribute("messege",gs.getGame().getMessege());
		return "game";
	}
	@PostMapping("/guess")
	public String Guess(@RequestParam int number,Model m) {
		m.addAttribute("messege",gs.GuessNumber(number));
		return "game";
	}
	@GetMapping("/reset")
    public String reset(Model m) {
        gs.resetGame();
        m.addAttribute("message", "Game reset! Guess between 1–100.");
        return "game";
    }
	
	
}
