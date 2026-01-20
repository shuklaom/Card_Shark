package main.java.com.cardshark.user;

import java.util.Set;
import java.util.UUID;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.Type;

import main.java.com.cardshark.inventory.playerdeck.PlayerDeck;

/**
 * A class that handles all information related to user. NOTE: Class is not
 * modified directly but through its respective repository.
 */
@Entity
@Table(name = "playerProfiles")
public class User implements Comparable<User> {
	/**
	 * The unique identification number for this profile.
	 */
	@Id
	@GeneratedValue(generator = "UUID")
	@GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
	@Column(updatable = false, nullable = false)
	@Type(type = "org.hibernate.type.UUIDCharType")
	private UUID id;

	/**
	 * The username for this profile (Must be unique).
	 */
	private String username;

	/**
	 * E-mail for the user.
	 */
	private String email;

	/**
	 * Password of user.
	 */
	private String password;

	/**
	 * The user's win to loss ratio.
	 */
	private double winLossRatio;

	/**
	 * The current level of the user.
	 */
	private int level;

	/**
	 * The rank of the user.
	 */
	@Enumerated(EnumType.STRING)
	private Ranks playerRank;

	/**
	 * User's decks, stored as a set of decks the hold card information.
	 */
	@OneToMany(mappedBy = "deckId")
	@OnDelete(action = OnDeleteAction.CASCADE)
	private Set<PlayerDeck> decks;
	
//	@OneToOne(mappedBy = "Lobby")
//	private Lobby lobby;

	/**
	 * Protected initialization method as user cannot be initialized without
	 * established parameters.
	 */
	protected User() {
	}

	/**
	 * Initialize user with expected parameters. User will auto generate their
	 * respective id when method is called.
	 * 
	 * @param username the username of the user
	 * @param email    the email of the user
	 * @param password the password of the user
	 */
	public User(String username, String email, String password) {
		this.username = username.trim();
		this.email = email.trim();
		this.password = password.trim();
		this.winLossRatio = 0.00;
		this.level = 0;
		this.playerRank = Ranks.BEGINNER;
	}

	/**
	 * Returns the user's id.
	 * 
	 * @return the user's id
	 */
	public UUID getId() {
		return id;
	}

	/**
	 * Returns the user's username.
	 * 
	 * @return the user's username
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * Sets the user's username to the provided parameter.
	 * 
	 * @param username the new username for the user
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * Returns the user's email.
	 * 
	 * @return the user's email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Sets the user's email to the provided parameter.
	 * 
	 * @param email the new email for the user
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * Returns the user's password.
	 * 
	 * @return the user's password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * Returns the user's win loss ratio.
	 * 
	 * @return the user's win loss ratio
	 */
	public double getWinLossRatio() {
		return winLossRatio;
	}

	/**
	 * Reset the user's password to the provided parameter.
	 * 
	 * @param password the new password of the user
	 */
	public void resetPassword(String password) {
		this.password = password;
	}

	/**
	 * Returns the user's level.
	 * 
	 * @return the user's level
	 */
	public int getLevel() {
		return level;
	}

	/**
	 * Returns the user's rank.
	 * 
	 * @return the user's rank
	 */
	public Ranks getRank() {
		return playerRank;
	}

	/*
	 * @Override public int compareTo(User other) { int compareUsername =
	 * username.compareTo(other.getUsername()); int compareEmail =
	 * email.compareTo(other.getEmail()); int compareId = id.compareTo(other.id); if
	 * (compareUsername != 0 && compareEmail != 0 && compareId != 0) { return
	 * compareId; }
	 * 
	 * return 0; }
	 */
	@Override
	public int compareTo(User other)
	{
		int compareLevel = other.getLevel();
		return this.getLevel() - compareLevel;
	}

	@Override
	public String toString() {
		return "Username: " + username + ", UUID: " + id;
	}
}
