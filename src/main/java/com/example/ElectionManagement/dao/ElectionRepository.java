package com.example.ElectionManagement.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ElectionManagement.entity.Election;

@Repository
public interface ElectionRepository extends JpaRepository<Election,Integer>{

}
