package in.scalive.votezy.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VoteRequestDTO {
	
	@NotNull(message = "Voter Id is required")
	Long voterId; // because voterId can never be negative it is coming from voter whose primary key is this 
	
	@NotNull(message = "Candidate Id is required")
	Long candidateId;

	public Long getVoterId() {
		return voterId;
	}

	public void setVoterId(Long voterId) {
		this.voterId = voterId;
	}

	public Long getCandidateId() {
		return candidateId;
	}

	public void setCandidateId(Long candidateId) {
		this.candidateId = candidateId;
	}
	
	
}
