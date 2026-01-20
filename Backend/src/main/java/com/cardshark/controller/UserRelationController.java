package main.java.com.cardshark.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import io.swagger.annotations.ApiOperation;
import main.java.com.cardshark.repository.UserRelationRepository;
import main.java.com.cardshark.user.UserRelation;

@Controller
@RequestMapping(path = "/userRelation")
public class UserRelationController
{
	@Autowired
	private UserRelationRepository userRelationRepository;

	@ApiOperation(value = "Add a UserRelation to the database ", response = String.class)
	@PostMapping(path = "/add")
	public @ResponseBody String addNewUserRelation(@RequestParam UUID userId, @RequestParam UUID friendId)
	{
		Optional<UserRelation> userRelation = userRelationRepository.findByUserIdAndFriendId(userId, friendId);
		if (userRelation.isEmpty())
		{
			UserRelation n = new UserRelation(userId, friendId, (byte) 1);
			userRelationRepository.save(n);
			n = new UserRelation(friendId, userId, (byte) 2);
			userRelationRepository.save(n);
			return "Saved";
		} else
		{
			return "User Relation already exists.";
		}
	}

	@ApiOperation(value = "Changes a user relation in the database to be accepted ", response = String.class)
	@PutMapping(path = "/accept")
	public @ResponseBody String acceptRequest(@RequestParam UUID userId, @RequestParam UUID friendId)
			throws IllegalStateException
	{
		Optional<UserRelation> userRelation = userRelationRepository.findByUserIdAndFriendId(userId, friendId);
		if (userRelation.isPresent())
		{
			byte state = userRelation.get().getState();
			switch (state)
			{
			case 0:
				return "Friendship already exists.";
			case 1:
				return "Friend request already sent.";
			case 2:
				userRelationRepository.updateUserRelationState(userId, friendId, (byte) 0);
				userRelationRepository.updateUserRelationState(friendId, userId, (byte) 0);
				return "Friend request accepted.";
			default:
				throw new IllegalStateException("State of UserRelation has no defined behavior.");
			}
		}
		
		return "Relation doesn't exist.";
	}

	@ApiOperation(value = "Get user relations from database using user id", response = List.class)
	@GetMapping(path = "/get/{id}")
	public @ResponseBody List<UserRelation> getAllUserRelationsOfUser(@PathVariable UUID id)
	{
		return userRelationRepository.findByUserId(id);

	}

	@ApiOperation(value = "Get user relations from database using user id that are friends", response = List.class)
	@GetMapping(path = "/get/{id}/friends")
	public @ResponseBody List<UserRelation> getAllFriendsOfUser(@PathVariable UUID id)
	{
		return userRelationRepository.findByUserIdAndState(id, (byte) 0);

	}

	@ApiOperation(value = "Get user relations from database using user id that have been sent by that user", response = List.class)
	@GetMapping(path = "/get/{id}/sentRequests")
	public @ResponseBody List<UserRelation> getAllSentRequestsOfUser(@PathVariable UUID id)
	{
		return userRelationRepository.findByUserIdAndState(id, (byte) 1);

	}

	@ApiOperation(value = "Get user relations from database using user id that are pending for the user", response = List.class)
	@GetMapping(path = "/get/{id}/pendingRequests")
	public @ResponseBody List<UserRelation> getAllPendingRequestsOfUser(@PathVariable UUID id)
	{
		return userRelationRepository.findByUserIdAndState(id, (byte) 2);

	}

	@ApiOperation(value = "Get all user relations from datababase", response = List.class)
	@GetMapping(path = "/all")
	public @ResponseBody List<UserRelation> getAllRelations()
	{
		return userRelationRepository.findAll();

	}

	@ApiOperation(value = "Delete a user relation between one user and another", response = String.class)
	@DeleteMapping(path = "/delete/{userId}")
	public @ResponseBody String deleteFriendForUser(@PathVariable UUID userId, @RequestParam UUID friendId)
	{
		Optional<UserRelation> n = userRelationRepository.findByUserIdAndFriendId(userId, friendId);
		if (n.isPresent())
		{
			userRelationRepository.delete(n.get());
			n = userRelationRepository.findByUserIdAndFriendId(friendId, userId);
			userRelationRepository.delete(n.get());
			return "Success";
		} else
		{
			return "Relation does not exist.";
		}
	}

	@ApiOperation(value = "Delete all user relations between users", response = String.class)
	@DeleteMapping(path = "/delete/{userId}/all")
	public @ResponseBody String deleteAllRelationshipsForUser(@PathVariable UUID userId)
	{
		List<UserRelation> n = userRelationRepository.findByUserId(userId);
		if (!n.isEmpty())
		{
			for (UserRelation temp : n)
			{
				Optional<UserRelation> m = userRelationRepository.findByUserIdAndFriendId(temp.getFriendId(), userId);
				userRelationRepository.delete(m.get());
				userRelationRepository.delete(temp);
			}
			return "Success";
		} else
		{
			return "User has no relationships to delete.";
		}
	}
}
