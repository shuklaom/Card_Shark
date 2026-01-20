package main.java.com.cardshark.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import main.java.com.cardshark.user.User;
import main.java.com.cardshark.user.Ranks;

/**
 * A class for handling storage, retrieval, and manipulation of user data.
 */
public interface UserRepository extends JpaRepository<User, UUID>
{
	/**
	 * A precise finding method that finds the specified username and returns its
	 * respective user. isEmpty() returns true if username is not in repository.
	 * 
	 * @param username specified username for user
	 * @return user of said username
	 */
	Optional<User> findByUsername(String username);

	/**
	 * A precise finding method that finds the specified user related to the
	 * email. isEmpty() returns true if email is not in repository.
	 * 
	 * @param email specified email of user
	 * @return user of said email
	 */
	Optional<User> findByEmail(String email);

	/**
	 * A search function built to find all usernames containing the substring
	 * keyword.
	 * 
	 * @param keyword term to search by
	 * @return list of profile usernames containing the keyword
	 */
	@Query("SELECT u FROM User u WHERE u.username LIKE %?1%")
	List<User> search(String keyword);

	/**
	 * Function to update the username of the user with the given id.
	 * 
	 * @param id       the id of the user to update
	 * @param username the new username for the user
	 */
	@Modifying
	@Transactional
	@Query("UPDATE User u SET u.username = ?2 WHERE u.id = ?1")
	void updateUsername(UUID id, String username);

	/**
	 * Function to update the email of the user with the given id.
	 * 
	 * @param id    the id of the user to update
	 * @param email the new email for the user
	 */
	@Modifying
	@Transactional
	@Query("UPDATE User u SET u.email = ?2 WHERE u.id = ?1")
	void updateEmail(UUID id, String email);

	/**
	 * Function to update the password of the user with the given id.
	 * 
	 * @param id       the id of the user to update
	 * @param password the new password for the user
	 */
	@Modifying
	@Transactional
	@Query("UPDATE User u SET u.password = ?2 WHERE u.id = ?1")
	void updatePassword(UUID id, String password);

	/**
	 * Function to update the win loss ratio of the user with the given id.
	 * 
	 * @param id           the id of the user to update
	 * @param winLossRatio the new winLossRatio for the user
	 */
	@Modifying
	@Transactional
	@Query("UPDATE User u SET u.winLossRatio = ?2 WHERE u.id = ?1")
	void updateWinLostRatio(UUID id, double winLossRatio);

	/**
	 * Function to update the level of the user with the given id.
	 * 
	 * @param id    the id of the user to update
	 * @param level the new level for the user
	 */
	@Modifying
	@Transactional
	@Query("UPDATE User u SET u.level = ?2 WHERE u.id = ?1")
	void updateLevel(UUID id, int level);

	/**
	 * Function to update the rank of the user with the given id.
	 * 
	 * @param id   the id of the user to update
	 * @param rank the new rank for the user
	 */
	@Modifying
	@Transactional
	@Query("UPDATE User u SET u.playerRank = ?2 WHERE u.id = ?1")
	void updateRank(UUID id, Ranks playerRank);
}
