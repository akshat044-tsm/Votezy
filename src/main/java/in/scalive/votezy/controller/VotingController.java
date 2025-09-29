package in.scalive.votezy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.scalive.votezy.dto.VoteRequestDTO;
import in.scalive.votezy.dto.VoteResponseDTO;
import in.scalive.votezy.entity.Vote;
import in.scalive.votezy.serivce.VotingService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/votes")
@CrossOrigin
public class VotingController {

	private VotingService votingService;

	@Autowired
	public VotingController(VotingService votingService) {
	
		this.votingService = votingService;
	}
	
	@PostMapping("/cast")
	public ResponseEntity<VoteResponseDTO> casteVote(@RequestBody @Valid VoteRequestDTO voteRequest){
		Vote v = votingService.castVote(voteRequest.getVoterId(), voteRequest.getCandidateId());
		VoteResponseDTO voteResponse = new VoteResponseDTO("Vote Casted Successfully",true,v.getVoterId(),v.getCandidateId());
		return new ResponseEntity<>(voteResponse,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Vote>> getAllVotes(){
		return new ResponseEntity<>(votingService.getAllVote(),HttpStatus.OK);
	}
	
}
