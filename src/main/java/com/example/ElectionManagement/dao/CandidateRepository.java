package com.example.ElectionManagement.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ElectionManagement.entity.Candidate;

public interface CandidateRepository extends JpaRepository<Candidate,Integer>{

	List<Candidate> findByElectionId(int electionId);

}
