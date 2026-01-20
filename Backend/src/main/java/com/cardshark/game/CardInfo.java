package main.java.com.cardshark.game;

import main.java.com.cardshark.inventory.card.Card;

public class CardInfo extends Card
{
	private double currentHp;
	
	/**
	 * 0 - Attack; 1 - Defense
	 */
	private byte mode;
	
	private boolean treatAsNull;
	
	public CardInfo(Card card) 
	{
		super(card.getCardName());
		currentHp = this.getHp();
		treatAsNull = false;
	}
	
	public CardInfo() 
	{
		treatAsNull = true;
	}
	
	public double getCurrentHp() 
	{
		return currentHp;
	}
	
	public void setCurrentHp(double hp) 
	{
		currentHp = hp;
	}
	
	public boolean treatAsNull() 
	{
		return treatAsNull;
	}
	
	public byte getMode() {
		return mode;
	}
	
	public void setMode(byte mode) 
	{
		this.mode = mode;
	}
	
	public void switchMode() 
	{
		switch(mode) 
		{
		case 0:
			mode = 1;
			break;
		case 1:
			mode = 0;
			break;
		}
	}
}
