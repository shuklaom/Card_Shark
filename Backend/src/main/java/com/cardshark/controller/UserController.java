package main.java.com.cardshark.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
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

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import main.java.com.cardshark.repository.UserRepository;
import main.java.com.cardshark.user.User;
import main.java.com.cardshark.user.Ranks;

/**
 * Controller for user functions. Handles repository storage, retrieval, and
 * manipulation of the user data.
 */
@Api(value = "UserController")
@Controller
@RequestMapping(path = "/user")
public class UserController
{
	/**
	 * 
	 */
	@Autowired
	private UserRepository userRepository;

	/**
	 * 
	 * @param username
	 * @param email
	 * @param password
	 * @return
	 */
	@ApiOperation(value = "Add a User to the database ", response = String.class)
	@PostMapping(path = "/add")
	public @ResponseBody String addNewUser(@RequestParam String username, @RequestParam String email,
			@RequestParam String password)
	{

		if (userRepository.findByUsername(username.trim()).isEmpty()
				&& userRepository.findByEmail(email.trim()).isEmpty())
		{
			User n = new User(username, email, password);
			userRepository.save(n);
			return "Saved";
		} else
		{
			return "Failed";
		}
	}

	/**
	 * @param id
	 * @param newUsername
	 * @return
	 */
	@ApiOperation(value = "Edit username of user in the database", response = String.class)
	@PutMapping(path = "/edit/username/{id}")
	public @ResponseBody String editUsername(@PathVariable UUID id, @RequestParam String newUsername)
	{
		// Gets user profile by the username that is passed in.
		Optional<User> profile = userRepository.findById(id);
		// Checks if the profile found above actually exists.
		if (profile.isPresent())
		{
			// Sets the username to the newUsername if the newUsername isn't already taken
			// by another account.
			if (userRepository.findByUsername(newUsername.trim()).isEmpty())
			{
				userRepository.updateUsername(id, newUsername);
				return "Updated Username";
			}
		}
		return "Failed to update username";
	}

	/**
	 * @param id
	 * @param newEmail
	 * @return
	 */
	@ApiOperation(value = "Edit email of user in the database", response = String.class)
	@PutMapping(path = "/edit/email/{id}")
	public @ResponseBody String editEmail(@PathVariable UUID id, @RequestParam String newEmail)
	{
		// Gets user profile by the id that is passed in.
		Optional<User> profile = userRepository.findById(id);
		// Checks if the profile found above actually exists.
		if (profile.isPresent())
		{
			// Sets email if the email isn't already taken by another account.
			if (userRepository.findByEmail(newEmail.trim()).isEmpty())
			{
				userRepository.updateEmail(id, newEmail);
				return "Updated Email";
			}
		}
		return "Failed to update Email";
	}

	/**
	 * @param id
	 * @param newPassword
	 * @return
	 */
	@ApiOperation(value = "Edit password of user in the database", response = String.class)
	@PutMapping(path = "/edit/password/{id}")
	public @ResponseBody String editPassword(@PathVariable UUID id, @RequestParam String newPassword)
	{
		// Gets user profile by the id that is passed in.
		Optional<User> profile = userRepository.findById(id);
		// Checks if the profile found above actually exists.
		if (profile.isPresent())
		{
			userRepository.updatePassword(id, newPassword);
			return "Updated Password";
		}
		return "Failed to update Password";
	}

	/**
	 * @param id
	 * @param winLossRatio
	 * @return
	 */
	@ApiOperation(value = "Edit win loss ratio of user in the database", response = String.class)
	@PutMapping(path = "/edit/winlossratio/{id}")
	public @ResponseBody String editWinLossRatio(@PathVariable UUID id, @RequestParam double winLossRatio)
	{
		Optional<User> profile = userRepository.findById(id);
		if (profile.isPresent())
		{
			userRepository.updateWinLostRatio(id, winLossRatio);
			return "Updated winLostRatio";
		}
		return "Failed to update winLostRatio";
	}

	/**
	 * @param id
	 * @param level
	 * @return
	 */
	@ApiOperation(value = "Edit level of user in the database", response = String.class)
	@PutMapping(path = "/edit/level/{id}")
	public @ResponseBody String editLevel(@PathVariable UUID id, @RequestParam int level)
	{
		Optional<User> profile = userRepository.findById(id);
		if (profile.isPresent())
		{
			userRepository.updateLevel(id, level);
			return "Updated Level";
		}
		return "Failed to update Level";
	}

	/**
	 * @param id
	 * @param playerRank
	 * @return
	 */
	@ApiOperation(value = "Edit rank of user in the database", response = String.class)
	@PutMapping(path = "/edit/playerrank/{id}")
	public @ResponseBody String editRank(@PathVariable UUID id, @RequestParam Ranks playerRank)
	{
		Optional<User> profile = userRepository.findById(id);
		if (profile.isPresent())
		{
			userRepository.updateRank(id, playerRank);
			return "Updated Rank";
		}
		return "Failed to update Rank";
	}

	/**
	 * 
	 * @param id
	 * @return
	 */
	@ApiOperation(value = "Get user from database using id", response = Optional.class)
	@GetMapping(path = "/getById/{id}")
	public @ResponseBody Optional<User> getUserId(@PathVariable UUID id)
	{
		return userRepository.findById(id);
	}

	/**
	 * 
	 * @param username
	 * @return
	 */
	@ApiOperation(value = "Get user from database using username", response = Optional.class)
	@GetMapping(path = "/getByUsername/{username}")
	public @ResponseBody Optional<User> getUserUsername(@PathVariable String username)
	{
		return userRepository.findByUsername(username);
	}

	/**
	 * 
	 * @param email
	 * @return
	 */
	@ApiOperation(value = "Get user from database using email", response = Optional.class)
	@GetMapping(path = "/getByEmail/{email}")
	public @ResponseBody Optional<User> getUserEmail(@PathVariable String email)
	{
		return userRepository.findByEmail(email);
	}

	/**
	 * 
	 * @return
	 */
	@ApiOperation(value = "Get list of Users in the database ", response = Iterable.class)
	@GetMapping(path = "/all")
	public @ResponseBody Iterable<User> getAllUsers()
	{
		return userRepository.findAll();
	}

	/**
	 * 
	 * @param keyword
	 * @return
	 */
	@ApiOperation(value = "Get user from database that's username holds the keyword", response = Optional.class)
	@GetMapping(path = "/search")
	public @ResponseBody Iterable<User> searchUsers(@RequestParam String keyword)
	{
		return userRepository.search(keyword);
	}

	/**
	 * 
	 * @param id
	 * @return
	 */
	@ApiOperation(value = "Delete user from database using id", response = String.class)
	@DeleteMapping(path = "/deleteById/{Id}")
	public @ResponseBody String deleteUserId(@PathVariable UUID id)
	{
		Optional<User> n = userRepository.findById(id);
		if (n.isPresent())
		{
			userRepository.delete(n.get());
			return "Success";
		}
		return "Failure";
	}

	/**
	 * 
	 * @param username
	 * @return
	 */
	@ApiOperation(value = "Delete user from database using username", response = String.class)
	@DeleteMapping(path = "/deleteByUsername/{username}")
	public @ResponseBody String deleteUserUsername(@PathVariable String username)
	{
		Optional<User> n = userRepository.findByUsername(username);
		if (n.isPresent())
		{
			userRepository.delete(n.get());
			return "Success";
		}
		return "Failure";
	}

	/**
	 * 
	 * @param email
	 * @return
	 */
	@ApiOperation(value = "Delete user from database using email", response = String.class)
	@DeleteMapping(path = "/deleteByEmail/{email}")
	public @ResponseBody String deleteUserEmail(@PathVariable String email)
	{
		Optional<User> n = userRepository.findByEmail(email);
		if (n.isPresent())
		{
			userRepository.delete(n.get());
			return "Success";
		}
		return "Failure";
	}

	/**
	 * 
	 * @return
	 */
	@ApiOperation(value = "Delete all users from database", response = String.class)
	@DeleteMapping(path = "/delete/all")
	public @ResponseBody String deleteAllUsers()
	{
		userRepository.deleteAll();
		return "Success";
	}
	
	@GetMapping(path = "/leaders")
	public @ResponseBody Iterable<User> getLeaderboard() {
		List<User> users = userRepository.findAll();
		User[] userList = new User[users.size()];
		Iterator<User> usersIterator = users.iterator();
		int i = 0;
		while (usersIterator.hasNext()) {
			userList[i] = usersIterator.next();
			++i;
		}
		Arrays.sort(userList);
		ArrayList<User> leaders = new ArrayList<>();
		i = 0;
		while (i < userList.length) {
			leaders.add(userList[i]);
			++i;
		}
		return leaders;
	}
}
