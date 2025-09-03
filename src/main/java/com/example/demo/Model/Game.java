package com.example.demo.Model;

public class Game {
	private int target;
	private String messege;
	public Game(int target) {
		// TODO Auto-generated constructor stub
		this.target=target;
		this.messege = "Game started! Guess a number between 1 and 100.";
	}
	public String getMessege() {
		return messege;
	}
	public void setMessege(String messege) {
		this.messege=messege;
	}
	public int getTarget() {
		return target;
	}

	public void setTarget(int target) {
		this.target = target;
	}
	
}
