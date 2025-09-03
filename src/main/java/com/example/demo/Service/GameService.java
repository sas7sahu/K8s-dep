package com.example.demo.Service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Game;

@Service
public class GameService {
	private Game game;
	private final Random random=new Random();
	
	public GameService() {
		resetGame();
	}
	public void resetGame() {
		game = new Game(random.nextInt(100));
	}
	public String GuessNumber(int number) {
		int target=game.getTarget();
		System.out.println(target);
		if(number<target) {
			game.setMessege("Too low try again");
		}else if(number>target) {
			game.setMessege("too high try again");
		}else {
			game.setMessege("Correct answer ");
		}
		return game.getMessege();
	}
	public Game getGame() {
        return game;
    }
}
