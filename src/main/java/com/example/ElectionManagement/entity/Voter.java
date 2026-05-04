package com.example.ElectionManagement.entity;

import java.util.*;
import jakarta.persistence.*;

@Entity
public class Voter {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Vid")
	private int id;
	private String name;
	private int age;
	
	private String contact;
	private String username;
	private String password;
	
	public String getUsername() {
		return username;
	}



	public void setUsername(String username) {
		this.username = username;
	}



	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}
	@OneToMany(mappedBy = "voter", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Vote> votes;
	
	
	@ElementCollection
	private Set<Integer> votedElections=new HashSet<>();

	public Voter() {
		super();
	}



	public int getId() {
		return id;
	}

	public Voter(String name, int age, String contact) {
		if(age<18) {
			throw new IllegalArgumentException("voter must be atleast 18");
		}
		this.name = name;
		this.age = age;
		this.contact = contact;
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

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if(age < 18) {
			throw new IllegalArgumentException("Voter must be atleast 18");
		}
		this.age = age;
	}

	public Set<Integer> getVotedElections() {
		return votedElections;
	}

	public void setVotedElections(Set<Integer> votedElections) {
		this.votedElections = votedElections;
	}

	
	public List<Vote> getVotes() {
		return votes;
	}

	public void setVotes(List<Vote> votes) {
		this.votes = votes;
	}
	public void vote(int electionId) {
		if (votedElections.contains(electionId)) {
			throw new RuntimeException("Voter has already voted");
		}
		votedElections.add(electionId);
	}
	

	
	
}
