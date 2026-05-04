package com.example.ElectionManagement.controller;

import java.util.*;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.example.ElectionManagement.entity.*;
import com.example.ElectionManagement.service.ElectionService;
import org.springframework.ui.Model;


@Controller
@RequestMapping("/elections")
public class ElectionController {
	
	private final ElectionService electionService;
	

	public ElectionController(ElectionService electionService) {
		super();
		this.electionService = electionService;
	}
	@GetMapping("/logout")
	public String Logout() {
		return "login";
	}
	
	@GetMapping("/list")
	public String listElections(Model model) {
		List<Election> elections = electionService.getAllElection();
	    model.addAttribute("elections",elections);
		return "elections/list-elections";
	}
	
	@GetMapping("/showFormForAdd")
	public String showFormForAdd(Model model) {
		model.addAttribute("election",new Election());
		return "elections/election-form";
	}
	
	@GetMapping("/{electionId}/showFormForAddCandidate")
	public String showFormForAddCandidate(@PathVariable("electionId")int electionId,Model model) {
		model.addAttribute("candidate",new Candidate());
		model.addAttribute("Eid",electionId);
		return "elections/candidate-form";
	}
	
	@GetMapping("/showFormForAddVoter")
	public String showFormForAddVoter(Model model) {
		model.addAttribute("voter",new Voter());
		return "elections/voter-form";
	}
	@GetMapping("voter/list")
	public String listVoters(Model model) {
		List<Voter> voters=electionService.getAllVoters();
		model.addAttribute("voters",voters);
		return "elections/list-voters";
	}
	@GetMapping("/showFormForUpdate")
	public String showFormForUpdate(@RequestParam("electionId") int electionId,Model model) {
		Election election=electionService.getElectionById(electionId);
		model.addAttribute("election",election);
		return "elections/election-form";
	}
	
	@PostMapping("/delete")
	public String deleteElection(@RequestParam("electionId") int electionId) {
		electionService.deleteElection(electionId);
		return "redirect:/elections/list";
	}
	
	@PostMapping("/viewVotedElections")
	public String viewVotedElection(@RequestParam("voterId")int voterId,Model model) {
		List<Election> votedElections=electionService.findElectionsVotedByVoter(voterId);
		model.addAttribute("votedElections",votedElections);
		return "elections/voter-voted-elections";
	}
	@PostMapping("/deleteVoter")
	public String deleteVoter(@RequestParam("voterId")int voterId) {
		electionService.deleteVoter(voterId);
		return "redirect:/elections/voter/list";
	}
	
	@PostMapping("/{electionId}/deleteCandidate")
	public String deleteCandidate(@PathVariable("electionId")int electionId,@RequestParam("candidateId")int candidateId) {
		electionService.deleteCandidate(candidateId);
		return "redirect:/elections/"+electionId+"/candidates";
	}
	@GetMapping("/{electionId}/candidates")
	public String listCandidates(@PathVariable("electionId")int electionId,Model model) {
		List<Candidate> candidates=electionService.getAllCandidateByElectionId(electionId);
		model.addAttribute("candidates",candidates);
		return "elections/list-candidates";
	}
	@GetMapping("/{electionId}/candidatesForElection")
	public String candidatesForElection(@PathVariable("electionId")int electionId,@RequestParam("voterId")int voterId,Model model) {
		List<Candidate> candidates=electionService.getAllCandidateByElectionId(electionId);
		model.addAttribute("electionId",electionId);
		model.addAttribute("voterId",voterId);
		model.addAttribute("candidates",candidates);
		return "elections/vote-to-candidate";
	}
	
	@GetMapping("/{electionId}/votersForVoting")
	public String votersForVoting(@PathVariable("electionId")int electionId,Model model) {
		List<Voter> voters=electionService.getAllVoters();
		model.addAttribute("electionId",electionId);
		model.addAttribute("voters",voters);
		
		return "elections/list-voters-for-voting";
	}
	
	@PostMapping("/{electionId}/{voterId}/vote")
	public String vote(@PathVariable("electionId")int electionId,@PathVariable("voterId")int voterId,@RequestParam("candidateId")int candidateId) {
		electionService.vote(electionId,voterId,candidateId);
		return "redirect:/elections/list";
	}
	
	
	@GetMapping("/results")
	public String viewResults(@RequestParam("electionId")int electionId,Model model) {
		Map<Candidate,Integer> results=electionService.getElectionResults(electionId);
		model.addAttribute("results",results);
		return "elections/results";
	}
	@PostMapping("/save")
	public String saveElection(@ModelAttribute("election")Election election) {
		electionService.saveElection(election);
		return "redirect:/elections/list";
	}
	@PostMapping("/saveVoter")
	public String saveVoter(@ModelAttribute("voter")Voter voter) {
		
	    
		electionService.registerVoter(voter);
		return "redirect:/elections/voter/list";
	}
	
	@PostMapping("/{electionId}/saveCandidate")
	public String saveCandidate(@PathVariable("electionId")int electionId,@ModelAttribute("candidate")Candidate candidate) {
		electionService.saveCandidate(electionId, candidate);
		return "redirect:/elections/"+electionId+"/candidates";
	}
	
	@GetMapping("/{electionId}/showFormForUpdateCandidate")
	public String updateCandidate(@PathVariable("electionId")int electionId,@RequestParam("candidateId")int candidateId,Model model) {
		Candidate candidate=electionService.getCandidateById(candidateId);
		model.addAttribute("electionId",electionId);
		model.addAttribute("candidate",candidate);
		return "elections/candidate-form";
	}
	
	@GetMapping("/showFormForUpdateVoter")
	public String updateVoter(@RequestParam("voterId")int voterId,Model model) {
		Voter voter=electionService.getVoterById(voterId);
		model.addAttribute("voter",voter);
		return "elections/voter-form";
	}
	
	
	
  
}
