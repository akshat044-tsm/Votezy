package in.scalive.votezy.serivce;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.scalive.votezy.entity.Candidate;
import in.scalive.votezy.entity.Vote;
import in.scalive.votezy.exception.ResourceNotFoundException;
import in.scalive.votezy.repository.CandidateRepository;

@Service
public class CandidateService {
	
	CandidateRepository candidateRepository;
	
	@Autowired
	public CandidateService(CandidateRepository candidateRepository) {
		this.candidateRepository=candidateRepository;
	}
	
	public Candidate addCandidate(Candidate candidate) {
		return candidateRepository.save(candidate);
	}
	
	public List<Candidate> getAllCandidates() {
		List<Candidate> candidates = candidateRepository.findAll();
		
		if(candidates == null) {
			throw new ResourceNotFoundException("No Candidate Data is Available");
		}
		
		return candidates;
	}
	public Candidate getCandidateById(Long id) {
		Candidate candidate = candidateRepository.findById(id).orElse(null);
		
		if(candidate == null) {
			throw new ResourceNotFoundException("Candidate of Id " + id + "is not found");
		}
		
		return candidate;
	}
	public Candidate updateCandidate(Long id, Candidate updatedCandidate) {
		Candidate candidate = candidateRepository.findById(id).orElse(null);
		
		if(candidate == null) {
			throw new ResourceNotFoundException("Candidate of Id " + id + "is not found");
		}
		
		if(updatedCandidate.getName() != null) {
			candidate.setName(updatedCandidate.getName());
		}
		if(updatedCandidate.getParty() != null) {
			candidate.setParty(updatedCandidate.getParty());
		}
		return candidateRepository.save(candidate);
	}
	
	public void deleteCandidate(Long id) { // note if we use orphan removal then vote and delted, along with candidate, but not voter
		Candidate candidate = getCandidateById(id);
		
		List<Vote> votes = candidate.getVote(); // but in this code only candidate will be delted and vote has null on it's refrence 
		for(Vote v : votes) {
			v.setCandidate(null);
		}
		candidate.getVote().clear();  
		candidateRepository.delete(candidate);
	}																																															
}
