package main.java.com.cardshark.user;

import java.util.UUID;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import org.hibernate.annotations.Type;

/**
 * A class for handling user relations. This primarily falls into friend list
 * functionality.
 */
@Entity
public class UserRelation
{
	/**
	 * The unique identification number of the userRelation.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;

	/**
	 * The unique identification number of the user.
	 */
	@Type(type = "org.hibernate.type.UUIDCharType")
	private UUID userId;

	/**
	 * The unique identification number of the friend.
	 */
	@Type(type = "org.hibernate.type.UUIDCharType")
	private UUID friendId;

	/**
	 * This holds all state information relating to the relation. 0 - friends, 1 -
	 * friend request sent, 2 - friend request to approve.
	 */
	private byte state;

	/**
	 * Protected initialization method as UserRelation cannot be initialized without
	 * established parameters.
	 */
	protected UserRelation()
	{
	}

	/**
	 * Initialize UserRelation with expected parameters. UserRelation will auto
	 * generate their respective id when method is called.
	 * 
	 * @param userId   the userId of the UserRelation
	 * @param friendId the friendId of the UserRelation
	 * @param state    the state of the UserRelation
	 */
	public UserRelation(UUID userId, UUID friendId, byte state)
	{
		this.userId = userId;
		this.friendId = friendId;
		this.state = state;
	}

	/**
	 * Returns the UserRelation's userId.
	 * 
	 * @return the UserRelation's userId
	 */
	public UUID getUserId()
	{
		return userId;
	}

	/**
	 * Sets the UserRelation's userId to the provided parameter.
	 * 
	 * @param userId the new userId for the UserRelation
	 */
	public void setUserId(UUID userId)
	{
		this.userId = userId;
	}

	/**
	 * Returns the UserRelation's friendId.
	 * 
	 * @return the UserRelation's friendId
	 */
	public UUID getFriendId()
	{
		return friendId;
	}

	/**
	 * Sets the UserRelation's friendId to the provided parameter.
	 * 
	 * @param friendId the new friendId for the UserRelation
	 */
	public void setFriendId(UUID friendId)
	{
		this.friendId = friendId;
	}

	/**
	 * Returns the UserRelation's state.
	 * 
	 * @return the UserRelation's state
	 */
	public byte getState()
	{
		return state;
	}

	/**
	 * Sets the UserRelation's state to the provided parameter.
	 * 
	 * @param state the new state for the UserRelation
	 */
	public void setState(byte state)
	{
		this.state = state;
	}
}
