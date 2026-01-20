package main.java.com.cardshark.game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;

import main.java.com.cardshark.inventory.card.Card;
import main.java.com.cardshark.inventory.playerdeck.PlayerDeck;

public class Game
{

	private UUID[] ids = new UUID[2];

	private PlayerDeck playerDeck1;

	private PlayerDeck playerDeck2;

	private CardInfo[][] board;

	/**
	 * A byte that represents which turn is active. Your turn is assigned based on
	 * order.
	 */
	private byte turn;

	/**
	 * Decides turn order.
	 */
	private int availableTurn;

	private double health1, health2;

	private boolean isDirty;

	public Game(PlayerDeck playerDeck1, PlayerDeck playerDeck2)
	{
		this.playerDeck1 = playerDeck1;
		this.playerDeck2 = playerDeck2;
		health1 = 1000.0;
		health2 = 1000.0;
		board = new CardInfo[4][6];
		this.turn = 0;
		availableTurn = 0;
		isDirty = true;
		for(int i = 0; i < 4; i++) 
		{
			for(int j = 0; j < 6; j++) 
			{
				board[i][j] = new CardInfo();
			}
		}
	}

	public void setIds(UUID[] ids)
	{
		this.ids = ids;
	}

	public UUID[] getIds()
	{
		return ids;
	}

	public void setIsDirty(boolean isDirty)
	{
		this.isDirty = isDirty;
	}

	public boolean getIsDirty()
	{
		return isDirty;
	}

	public void setPlayerDeck1(PlayerDeck deck)
	{
		playerDeck1 = deck;
	}

	public PlayerDeck getPlayerDeck1()
	{
		return playerDeck1;
	}

	public void setPlayerDeck2(PlayerDeck deck)
	{
		playerDeck2 = deck;
	}

	public PlayerDeck getPlayerDeck2()
	{
		return playerDeck2;
	}

	public void setHealth1(double health)
	{
		this.health1 = health;
	}

	public double getHealth1()
	{
		return health1;
	}

	public void setHealth2(double health)
	{
		this.health2 = health;
	}

	public double getHealth2()
	{
		return health2;
	}

	public int getAvailableTurn()
	{
		int toReturn = availableTurn;
		availableTurn++;
		return toReturn;
	}

	public CardInfo[][] getBoard()
	{
		return board;
	}

	public List<Card> getHand()
	{
		switch (turn)
		{
		case 0:
			return pickRadomFromDeck(playerDeck1);
		case 1:
			return pickRadomFromDeck(playerDeck2);
		}
		return null;
	}

	private List<Card> pickRadomFromDeck(PlayerDeck deck)
	{
		Set<Card> cards = deck.getCards();
		Card[] cardArray = (Card[]) cards.toArray();
		Random rand = new Random();
		List<Card> toReturn = new ArrayList<>();
		while (toReturn.size() < 5)
		{
			toReturn.add(cardArray[rand.nextInt(cards.size())]);
		}
		return toReturn;
	}

	public boolean playCardToField(Card card, int row, int coll)
	{
		if (board[row][coll].treatAsNull())
		{
			switch (turn)
			{
			case 0:
				if (row == 0)
				{
					isDirty = true;
					CardInfo cardInfo = new CardInfo(card);
					cardInfo.setMode((byte) 1);
					board[row][coll] = cardInfo;
					return true;

				} else if (row == 1)
				{
					isDirty = true;
					CardInfo cardInfo = new CardInfo(card);
					cardInfo.setMode((byte) 0);
					board[row][coll] = cardInfo;
					return true;
				}
				break;
			case 1:
				if (row == 2)
				{
					isDirty = true;
					CardInfo cardInfo = new CardInfo(card);
					cardInfo.setMode((byte) 0);
					board[row][coll] = cardInfo;
					return true;
				} else if (row == 3)
				{
					isDirty = true;
					CardInfo cardInfo = new CardInfo(card);
					cardInfo.setMode((byte) 1);
					board[row][coll] = cardInfo;
					return true;
				}
				break;
			}
		}

		return false;
	}

	public boolean attack(Card card, int row, int coll, int intialRow, int intialCol)
	{
		if (!board[row][coll].treatAsNull())
		{
			CardInfo cardInfo = board[row][coll];
			switch (turn)
			{
			case 0:
				if ((row == 2 || row == 3) && intialRow == 1)
				{
					this.damage(cardInfo, card, row, coll);
					return true;

				}
				break;
			case 1:
				if ((row == 0 || row == 1) && intialRow == 2)
				{
					this.damage(cardInfo, card, row, coll);
					return true;
				}
				break;
			}
		}

		return false;
	}

	private void damage(CardInfo cardInfo, Card card, int row, int coll)
	{
		byte mode = cardInfo.getMode();
		switch (mode)
		{
		case 0:
			cardInfo.setCurrentHp(cardInfo.getCurrentHp() - card.getAttack());
			break;
		case 1:
			double damage = card.getAttack() - cardInfo.getDefence();
			if (damage > 0.0)
			{
				cardInfo.setCurrentHp(cardInfo.getCurrentHp() - card.getAttack());
			}
			break;
		}
		if (cardInfo.getCurrentHp() <= 0.0)
		{
			board[row][coll] = new CardInfo();
			damageToHp(cardInfo.getCurrentHp());
		}

		isDirty = true;
	}

	private void damageToHp(double damage)
	{
		switch (turn)
		{
		case 0:
			health2 += damage;
			break;
		case 1:
			health1 += damage;
			break;
		}
	}

	public boolean changeMode(Card card, int row, int col, int intialRow, int intialCol)
	{
		switch (turn)
		{
		case 0:
			if (col == intialCol && ((row == 1 && intialRow == 0) || (row == 0 && intialRow == 1)))
			{
				swapCards(row, col, intialRow, intialCol);
				return true;
			}
			break;
		case 1:
			if (col == intialCol && ((row == 2 && intialRow == 3) || (row == 3 && intialRow == 2)))
			{
				swapCards(row, col, intialRow, intialCol);
				return true;
			}
			break;
		}
		return false;
	}

	private void swapCards(int row, int col, int intialRow, int intialCol)
	{
		CardInfo cardInfo = board[row][col];
		CardInfo temp = board[intialRow][intialCol];

		cardInfo.switchMode();

		temp.switchMode();

		board[row][col] = temp;
		board[intialRow][intialCol] = cardInfo;
	}

	public boolean directDamage(Card card)
	{
		switch (turn)
		{
		case 0:
			health2 -= card.getAttack();
			break;
		case 1:
			health1 -= card.getAttack();
			break;
		}
		return true;
	}

	public byte getTurn()
	{
		return turn;
	}

	public void endTurn()
	{
		switch (turn)
		{
		case 0:
			turn = 1;
			break;
		case 1:
			turn = 0;
			break;
		default:
			turn = 0;
			break;
		}
	}

	public boolean isFinished()
	{
		return health1 <= 0 || health2 <= 0;
	}
}
