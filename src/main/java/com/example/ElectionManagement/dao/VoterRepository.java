package com.example.ElectionManagement.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ElectionManagement.entity.Voter;

public interface VoterRepository extends JpaRepository<Voter, Integer> {
    Voter findByUsername(String username);
}

