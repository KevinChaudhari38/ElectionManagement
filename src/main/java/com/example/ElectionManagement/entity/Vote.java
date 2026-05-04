package com.example.ElectionManagement.entity;

import jakarta.persistence.*;

@Entity
public class Vote {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@ManyToOne
	@JoinColumn(name = "election_id", nullable = false)
	private Election election;

	@ManyToOne
	@JoinColumn(name = "voter_id", nullable = false)
	private Voter voter;

	@ManyToOne
	@JoinColumn(name = "candidate_id", nullable = false)
	private Candidate candidate;

	public Vote() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Election getElection() {
		return election;
	}

	public Vote(Election election, Voter voter, Candidate candidate) {
		super();
		this.election = election;
		this.voter = voter;
		this.candidate = candidate;
	}

	public void setElection(Election election) {
		this.election = election;
	}

	public Voter getVoter() {
		return voter;
	}

	public void setVoter(Voter voter) {
		this.voter = voter;
	}

	public Candidate getCandidate() {
		return candidate;
	}

	public void setCandidate(Candidate candidate) {
		this.candidate = candidate;
	}

	public void castVote(Voter voter, Candidate candidate, Election election) {
		this.voter = voter;
		this.candidate = candidate;
		this.election = election;
		candidate.incrementVoteCount();
	}
}
