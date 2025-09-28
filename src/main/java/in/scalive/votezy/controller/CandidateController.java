package in.scalive.votezy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.scalive.votezy.entity.Candidate;
import in.scalive.votezy.serivce.CandidateService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/candidate")
@CrossOrigin
public class CandidateController {
	
	private CandidateService candidateService;
	
	@Autowired
	public CandidateController(CandidateService candidateService) {
		this.candidateService=candidateService;
	}
	
	@PostMapping("/add")
	public ResponseEntity<Candidate> addCandidate(@RequestBody @Valid Candidate candidate){
		Candidate savedCandidate = candidateService.addCandidate(candidate);
		return new ResponseEntity<>(savedCandidate,HttpStatus.OK);
	}
	
	@RequestMapping
	public ResponseEntity<List<Candidate>> getAllCandidates(){
		return new ResponseEntity<>(candidateService.getAllCandidates(),HttpStatus.OK);
	}
	
	@RequestMapping("/{id}")
	public ResponseEntity<Candidate> getCandidateById(@PathVariable Long id){
		return new ResponseEntity<>(candidateService.getCandidateById(id),HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Candidate> updateCandidate(@PathVariable Long id, @RequestBody Candidate candidate){
		Candidate updatedCandidate = candidateService.updateCandidate(id, candidate); 
		return new ResponseEntity<>(updatedCandidate,HttpStatus.OK);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteCandidate(@PathVariable Long id){
		candidateService.deleteCandidate(id);
		return new ResponseEntity<>("Candidate with Id" + id + "deleted Sucessfully",HttpStatus.OK);
	}
}
