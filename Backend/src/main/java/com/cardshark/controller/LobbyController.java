package main.java.com.cardshark.controller;

import java.util.Iterator;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import io.swagger.annotations.Api;
import main.java.com.cardshark.game.lobby.Lobby;
import main.java.com.cardshark.repository.LobbyRepository;
import main.java.com.cardshark.repository.UserRepository;
import main.java.com.cardshark.user.User;

@Api(value = "LobbyController", description = "Controller for the lobby.")
@Controller
@RequestMapping(path = "/lobby")
public class LobbyController {
	@Autowired
	private LobbyRepository lobbyRepository;
	@Autowired
	private UserRepository userRepository;
	
	@PostMapping(path = "/create")
	public @ResponseBody Lobby createLobby(@RequestParam UUID lobbyHost) {
		Lobby lobby = null;
		try {
			if(userRepository.findById(lobbyHost).isPresent()) {
				lobby = new Lobby(getLobbyNumber(), userRepository.findById(lobbyHost).get());
				lobbyRepository.save(lobby);
			}
		} catch (Exception e) {
			
		}
		return lobby;
	}
	
	private int getLobbyNumber() {
		int i = 0;
		while(true) {
			if(lobbyRepository.findById(i).isEmpty()) {
				return i;
			}
			else i++;
		}
	}
	
	@GetMapping(path = "/join")
	public @ResponseBody Lobby joinLobby(@RequestParam String lobbyId, @RequestParam UUID userId) {
		Lobby lobby = null;
		Iterable<Lobby> lobbies = lobbyRepository.findAll();
		Iterator<Lobby> lobbyIterator = lobbies.iterator();
		if (lobbyId.matches("any")) {
			while (lobbyIterator.hasNext()) {
				lobby = lobbyIterator.next();
				if (!lobby.isFull()) {
					User newMember = userRepository.findById(userId).get();
					lobby.addMember(newMember);
					break;
				}
			}
		}
		else {
			while (lobbyIterator.hasNext()) {
				lobby = lobbyIterator.next();
				if (lobby.getLobbyHost().getId().toString().matches(lobbyId)) {
					User newMember = userRepository.findById(userId).get();
					lobby.addMember(newMember);
					break;
				}
			}
		}
		return lobby;
	}
	
	@GetMapping(path = "/isLobbyFull")
	public @ResponseBody String isLobbyFull(@RequestParam int lobbyId) {
		String returnStr = "";
		Lobby lobby = lobbyRepository.findById(lobbyId).get();
		if (lobby.isFull()) {
			returnStr += "true";
		}
		else {
			returnStr += "false";
		}
		return returnStr;
	}
	
	@GetMapping(path = "/all")
	public @ResponseBody Iterable<Lobby> getAllLobbys() {
		return lobbyRepository.findAll();
	}
	
	@DeleteMapping(path = "/deleteAll")
	public @ResponseBody String deleteAllLobbys() {
		lobbyRepository.deleteAll();
		return "Deleted All";
	}
}
