package com.example.ElectionManagement.controller;

import com.example.ElectionManagement.dao.VoteRepository;
import com.example.ElectionManagement.dao.VoterRepository;
import com.example.ElectionManagement.entity.Election;
import com.example.ElectionManagement.entity.Voter;
import com.example.ElectionManagement.service.ElectionService;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class VoterController {

    private final ElectionService electionService;
    
    @Autowired
    private VoteRepository voteRepository;

    @Autowired
    private VoterRepository voterRepository;

    public VoterController(ElectionService electionService) {
        this.electionService = electionService;
       
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("voter", new Voter());
        return "register";
    }

    @PostMapping("/register")
    public String registerVoter(@ModelAttribute("voter") Voter voter) {	  
    	    electionService.registerVoter(voter);
    	    return "redirect:/login";
    }
    
    @GetMapping("/home")
    public String VoterHome(Principal principal,Model model) {
    	Voter voter = voterRepository.findByUsername(principal.getName());
    	List<Election> votedElections = voteRepository.findElectionsVotedByVoter(voter.getId());
        model.addAttribute("votedElections", votedElections);

        return "/home";
    }
    
}
