package main.java.com.cardshark.game.lobby;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import io.swagger.annotations.ApiModelProperty;
import main.java.com.cardshark.user.User;

@Entity
public class Lobby implements Comparable<Lobby>{
	
	@ApiModelProperty(notes = "Id of the lobby", name = "id", required = true, value = "id")
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int lobbyId;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "lobbyHost", referencedColumnName = "id")
	private User lobbyHost;
	
//	@OneToMany(mappedBy = "id")
	@OneToMany(cascade = { CascadeType.ALL })
	@JoinTable(name = "Lobby_Members", joinColumns = { @JoinColumn(name = "lobbyId") }, inverseJoinColumns = {
			@JoinColumn(name = "id") }

	)
//	@OnDelete(action = OnDeleteAction.CASCADE)
	private Set<User> lobbyMembers = new HashSet<>();
	
	public Lobby(int lobbyId, User lobbyHost) {
		this.lobbyId = lobbyId;
		this.lobbyHost = lobbyHost;
		lobbyMembers.add(lobbyHost);
	}
	
	public Lobby() {}
	
	public User getLobbyHost() {
		return this.lobbyHost;
	}
	
	public int getLobbyId() {
		return this.lobbyId;
	}
	
	public void addMember(User member) {
		lobbyMembers.add(member);
	}
	
	public Set<User> getMembers() {
		return lobbyMembers;
	}
	
	public boolean isFull() {
		if (lobbyMembers.size() == 2) {
			return true;
		}
		else {
			return false;
		}
	}
	
	@Override
	public int compareTo(Lobby o) {
		// TODO Auto-generated method stub
		return 0;
	}
}
