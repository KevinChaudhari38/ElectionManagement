package com.example.ElectionManagement.service;

import com.example.ElectionManagement.entity.Candidate;
import com.example.ElectionManagement.entity.Election;
import com.example.ElectionManagement.entity.Voter;
import java.util.List;
import java.util.Map;

public interface ElectionService {
   
    List<Election> getAllElection();
    Election getElectionById(int electionId);
    void saveElection(Election election);
    void updateElection(int electionId,Election updatedElection);
    void deleteElection(int electionId);
    List<Election> findElectionsVotedByVoter(int voterId);
    
    List<Candidate> getAllCandidateByElectionId(int elctionId);
    Candidate getCandidateById(int candidateId);
    void saveCandidate(int electionId,Candidate candidate);
    void updateCandidate(int candidateId,Candidate updatedCandidate);
    void deleteCandidate(int candidateId);
    
    List<Voter> getAllVoters();
    Voter getVoterById(int voterId);
    void registerVoter(Voter voter);
    void updateVoter(int voterId,Voter updatedVoter);
    void deleteVoter(int voterId);
    
    
    boolean hasVoterVoted(int electionId,int voterId);
    void vote(int electionId,int voterId,int candidateId);
    int countVotesForCandidate(int electionId,int candidateId);
    Map<Candidate,Integer> getElectionResults(int electionId);
    
}

