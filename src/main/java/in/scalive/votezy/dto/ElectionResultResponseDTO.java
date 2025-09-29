package in.scalive.votezy.dto;

import lombok.Data;

@Data
public class ElectionResultResponseDTO {
	
	private String ElectionName;
	private int totalVotes;
	private long winnerId;
	private int winnerVotes;
	
	public ElectionResultResponseDTO(String electionName, int totalVotes, long winnerId, int winnerVotes) {
		
		ElectionName = electionName;
		this.totalVotes = totalVotes;
		this.winnerId = winnerId;
		this.winnerVotes = winnerVotes;
	}

	public String getElectionName() {
		return ElectionName;
	}

	public void setElectionName(String electionName) {
		ElectionName = electionName;
	}

	public int getTotalVotes() {
		return totalVotes;
	}

	public void setTotalVotes(int totalVotes) {
		this.totalVotes = totalVotes;
	}

	public long getWinnerId() {
		return winnerId;
	}

	public void setWinnerId(long winnerId) {
		this.winnerId = winnerId;
	}

	public int getWinnerVotes() {
		return winnerVotes;
	}

	public void setWinnerVotes(int winnerVotes) {
		this.winnerVotes = winnerVotes;
	}
	
	
	
}
