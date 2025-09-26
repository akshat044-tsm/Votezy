package in.scalive.votezy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.scalive.votezy.entity.Candidate;
import in.scalive.votezy.entity.Voter;

public interface CandidateRepository extends JpaRepository<Candidate,Long>{
	
	List<Candidate> findAllByOrderByVoteCountDesc();
}
