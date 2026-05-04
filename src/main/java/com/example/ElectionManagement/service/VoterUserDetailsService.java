package com.example.ElectionManagement.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.ElectionManagement.dao.VoterRepository;
import com.example.ElectionManagement.entity.Voter;

@Service
public class VoterUserDetailsService implements UserDetailsService {

    private final VoterRepository voterRepository;
   
    
    public VoterUserDetailsService(VoterRepository voterRepository) {
        this.voterRepository = voterRepository;
        
    }
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Voter voter = voterRepository.findByUsername(username);
        if (voter == null) {
            throw new UsernameNotFoundException("Voter not found");
        }
        
        return User.withUsername(voter.getUsername())
                   .password(voter.getPassword())
                   .roles("VOTER")
                   .build();
    }
}
