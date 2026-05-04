package com.example.ElectionManagement.service;

import com.example.ElectionManagement.entity.Candidate;
import com.example.ElectionManagement.entity.Election;
import com.example.ElectionManagement.entity.Vote;
import com.example.ElectionManagement.entity.Voter;
import com.example.ElectionManagement.dao.CandidateRepository;
import com.example.ElectionManagement.dao.ElectionRepository;
import com.example.ElectionManagement.dao.VoteRepository;
import com.example.ElectionManagement.dao.VoterRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ElectionServiceImpl implements ElectionService {
	@Autowired
	private ElectionRepository electionRepository;
	
	@Autowired
	private CandidateRepository candidateRepository;
	
	@Autowired
	private VoterRepository voterRepository;
	
	@Autowired
	private VoteRepository voteRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder; 

	public ElectionServiceImpl(ElectionRepository electionRepository, CandidateRepository candidateRepository,
			VoterRepository voterRepository,VoteRepository voteRepository) {
		super();
		this.electionRepository = electionRepository;
		this.candidateRepository = candidateRepository;
		this.voterRepository = voterRepository;
		this.voteRepository=voteRepository;
	}
	public List<Election> getAllElection(){
		return electionRepository.findAll();
	}
	public Election getElectionById(int electionId) {
		return electionRepository.findById(electionId).orElseThrow(()->new RuntimeException("election not found with id : "+electionId));
	}
	
    public void saveElection(Election election) {
    	electionRepository.save(election);
    }
    public void updateElection(int electionId, Election updatedElection) {
    	Election old=getElectionById(electionId);
    	old.setDueDate(updatedElection.getDueDate());
    	old.setElectionName(updatedElection.getElectionName());
    	electionRepository.save(old);
    }
	public void deleteElection(int electionId) {
		electionRepository.deleteById(electionId);
	}
	public List<Election> findElectionsVotedByVoter(int voterId){
		List<Election> votedElections=voteRepository.findElectionsVotedByVoter(voterId);
		 System.out.println("Elections Voted By Voter ID " + voterId + ": " + votedElections);
		return votedElections;
	}
	
	
	public List<Candidate> getAllCandidateByElectionId(int electionId){
		return candidateRepository.findByElectionId(electionId);
	}
	public Candidate getCandidateById(int candidateId) {
		return candidateRepository.findById(candidateId).orElseThrow(()->new RuntimeException("candidate not found by id :- " + candidateId));
	}
	public void saveCandidate(int electionId,Candidate candidate) {
		
		Election election=getElectionById(electionId);
		if (election == null) {
	        throw new RuntimeException("Election not found for ID: " + electionId);
	    }
		candidate.setElection(election);
		System.out.println("Saving candidate: " + candidate.getName() + " for Election: " + election.getElectionName());
		candidateRepository.save(candidate);
	}
	public void updateCandidate(int candidateId,Candidate updatedCandidate) {
		Candidate old=getCandidateById(candidateId);
		old.setContact(updatedCandidate.getContact());
		old.setName(updatedCandidate.getName());
		old.setParty(updatedCandidate.getParty());
		candidateRepository.save(old);
	}
	
	public void deleteCandidate(int candidateId) {
		candidateRepository.deleteById(candidateId);
	}
	
	public List<Voter> getAllVoters(){
		return voterRepository.findAll();
	}
	
	public Voter getVoterById(int voterId) {
		return voterRepository.findById(voterId).orElseThrow(()->new RuntimeException("Voter not found by id :- "+voterId));
	}
	public void registerVoter(Voter voter) {
		System.out.println("Raw Password Before Hashing: " + voter.getPassword());

	    String hashedPassword = passwordEncoder.encode(voter.getPassword());
	    System.out.println("Hashed Password: " + hashedPassword);

	    voter.setPassword(hashedPassword); // Store hashed password in DB
	    voterRepository.save(voter);
	}
	public void updateVoter(int voterId,Voter updatedVoter) {
		Voter old=getVoterById(voterId);
		old.setName(updatedVoter.getName());
		old.setAge(updatedVoter.getAge());
		old.setContact(updatedVoter.getContact());
		voterRepository.save(old);
	}
	public void deleteVoter(int voterId) {
		voterRepository.deleteById(voterId);
	}
	
	public boolean hasVoterVoted(int electionId,int voterId) {
		Voter voter=getVoterById(voterId);
		return voter.getVotedElections().contains(electionId);
	}
	
	public void vote(int electionId,int voterId,int candidateId) {
		if(hasVoterVoted(electionId,voterId)) {
			throw new RuntimeException("voter has already voted");
		}
		Candidate candidate=getCandidateById(candidateId);
		Voter voter=getVoterById(voterId);
		Election election=getElectionById(electionId);
		Vote vote=new Vote(election,voter,candidate);
		voteRepository.save(vote);
		
		voter.getVotedElections().add(electionId);
		voterRepository.save(voter);
		candidate.incrementVoteCount();
		candidateRepository.save(candidate);
	}
	
	public int countVotesForCandidate(int electionId,int candidateId) {
		return candidateRepository.findById(candidateId).map(Candidate::getVoteCount).orElse(0);
	}
	
	public Map<Candidate,Integer> getElectionResults(int electionId){
		List<Candidate> candidates=getAllCandidateByElectionId(electionId);
		Map<Candidate,Integer> results=new HashMap<>();
		for(Candidate candidate:candidates) {
			results.put(candidate,candidate.getVoteCount());
		}
		return results;
	}

}
