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

import in.scalive.votezy.dto.ElectionResultRequestDTO;
import in.scalive.votezy.dto.ElectionResultResponseDTO;
import in.scalive.votezy.entity.ElectionResult;
import in.scalive.votezy.serivce.ElectionResultService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/election-result")
@CrossOrigin
public class ElectionResultController {
	private ElectionResultService electionResultService;
	
	@Autowired
	public ElectionResultController(ElectionResultService electionResultService) {
		this.electionResultService=electionResultService;
	}
	
	@PostMapping("/declare")
	public ResponseEntity<ElectionResultResponseDTO> declareElectionResult(@RequestBody @Valid ElectionResultRequestDTO electionResultDTO){
		ElectionResult result = electionResultService.declareElectionResult(electionResultDTO.getElectionName());
		String returnElectionName = result.getElectionName();
		int returnTotalVote = result.getTotalVotes();
		long returnWinnerId = result.getWinnerId();
		int returnTotalVotes = result.getTotalVotes();
		
		ElectionResultResponseDTO electionResponseDTO = new ElectionResultResponseDTO(returnElectionName,returnTotalVote,returnWinnerId,returnTotalVotes);
		return new ResponseEntity<>(electionResponseDTO,HttpStatus.OK);
	}
	@GetMapping
	public ResponseEntity<List<ElectionResult>> getAllResults(){
		List<ElectionResult> results = electionResultService.getAllResults();
		return ResponseEntity.ok(results);
	}
}
