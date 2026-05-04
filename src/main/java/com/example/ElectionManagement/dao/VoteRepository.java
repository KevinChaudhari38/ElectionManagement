package com.example.ElectionManagement.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.ElectionManagement.entity.Election;
import com.example.ElectionManagement.entity.Vote;

public interface VoteRepository extends JpaRepository<Vote,Integer>{
	@Query("SELECT v.election FROM Vote v WHERE v.voter.id = :voterId")
    List<Election> findElectionsVotedByVoter(@Param("voterId") int voterId);
}
