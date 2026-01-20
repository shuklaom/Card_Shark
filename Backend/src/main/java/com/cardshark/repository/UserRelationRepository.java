package main.java.com.cardshark.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import main.java.com.cardshark.user.UserRelation;

/**
 * A class for handling storage, retrieval, and manipulation of user relation
 * data.
 */
public interface UserRelationRepository extends JpaRepository<UserRelation, Long>
{
	/**
	 * A precise finding method that finds the specified userId and returns all
	 * instances of it in the repository. isEmpty() returns true if userId is not in
	 * repository.
	 * 
	 * @param userId the userId of the UserRelation(s) to find
	 * @return a list of UserRelation(s) that have the specified userId
	 */
	List<UserRelation> findByUserId(UUID userId);

	/**
	 * A precise finding method that finds a specific UserRelation with the
	 * respective userId and friendId. isEmpty() returns true if userId is not in
	 * repository.
	 * 
	 * @param userId   the userId of the UserRelation to find
	 * @param friendId the friendId of the UserRelation to find
	 * @return UserRelation with the specified userId and friendId
	 */
	Optional<UserRelation> findByUserIdAndFriendId(UUID userId, UUID friendId);

	/**
	 * A precise finding method that finds the specified userId and returns all
	 * instances of it with the state specified in the repository. isEmpty() returns
	 * true if userId is not in repository or no instances of that state exist for
	 * the user.
	 * 
	 * @param userId the userId of the UserRelation(s) to find
	 * @param state  the state the UserRelation(s) are in
	 * @return
	 */
	List<UserRelation> findByUserIdAndState(UUID userId, byte state);

	/**
	 * Function to update the state of the UserRelation with the given userId and
	 * friendId.
	 * 
	 * @param userId   the userId of the UserRelation
	 * @param friendId the friendId of the UserRelation
	 * @param state    the new state of the UserRelation
	 */
	@Modifying
	@Transactional
	@Query("UPDATE UserRelation u SET u.state = ?3 WHERE u.userId = ?1 AND u.friendId = ?2")
	void updateUserRelationState(UUID userId, UUID friendId, byte state);
}
