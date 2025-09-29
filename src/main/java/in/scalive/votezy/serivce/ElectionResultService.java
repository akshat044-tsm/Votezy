package in.scalive.votezy.serivce;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import in.scalive.votezy.entity.Candidate;
import in.scalive.votezy.entity.ElectionResult;
import in.scalive.votezy.exception.ResourceNotFoundException;
import in.scalive.votezy.repository.CandidateRepository;
import in.scalive.votezy.repository.ElectionResultRepository;
import in.scalive.votezy.repository.VoteRepository;

@Service
public class ElectionResultService {
	
	private CandidateRepository candidateRepository;
	private ElectionResultRepository electionResultRepository;
	private VoteRepository voteRepository;
	
	
	public ElectionResultService(CandidateRepository candidateRepository,
			ElectionResultRepository electionResultRepostiory, VoteRepository voteRepository) {
		 
		this.candidateRepository = candidateRepository;
		this.electionResultRepository = electionResultRepostiory;
		this.voteRepository = voteRepository;
	}
	public ElectionResult declareElectionResult(String electionName) {
		Optional<ElectionResult> existingResult = this.electionResultRepository.findByElectionName(electionName);
		
		if(existingResult.isPresent()) {
			return existingResult.get();
		}
		
		if(voteRepository.count() == 0) {
			throw new IllegalStateException("Cannot declare the result as no vote have been casted");
		}
		List<Candidate> allCandidates = candidateRepository.findAllByOrderByVoteCountDesc();
		
		if(allCandidates.isEmpty()) {
			throw new ResourceNotFoundException("No Candidate Available");
		}
		
		int totalVote = 0;
		for(Candidate candidate : allCandidates) {
			totalVote += candidate.getVoteCount();
		}
		ElectionResult result = new ElectionResult();
		result.setElectionName(electionName);
		result.setTotalVotes(totalVote);
		result.setWinner(allCandidates.get(0));
		
		return electionResultRepository.save(result);
	}
	public List<ElectionResult> getAllResults(){
		return electionResultRepository.findAll();
	}
	
}
