package com.example.ElectionManagement.entity;

import java.util.List;
import jakarta.persistence.*;

@Entity
public class Candidate {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Cid")
	private int id;
	private String name;
	private String party;
	private String contact;
	
    
	@Column(nullable=false)
	private int voteCount = 0; 

	@ManyToOne
	@JoinColumn(name = "election_id", nullable = false)
	private Election election;

	@OneToMany(mappedBy = "candidate", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Vote> votes;
	
	public Candidate() {
		super();
	}

	

	public Candidate(String name, String party, String contact,Election election) {
		super();
		this.name = name;
		this.party = party;
		this.contact = contact;
		this.election=election;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getParty() {
		return party;
	}

	public void setParty(String party) {
		this.party = party;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public Election getElection() {
		return election;
	}

	public void setElection(Election election) {
		this.election = election;
	}

	public List<Vote> getVotes() {
		return votes;
	}

	public void setVotes(List<Vote> votes) {
		this.votes = votes;
	}

	public int getVoteCount() {
		return voteCount;
	}
	
	public void incrementVoteCount() {
		this.voteCount++;
	}
}
