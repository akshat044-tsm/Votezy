package in.scalive.votezy.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
public class ElectionResult {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message="ElectionName is Required")
	private String  electionName;
	
	
	private int totalVotes;
	
	@OneToOne
	@JoinColumn(name="winner_id")
	private Candidate winner;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getElectionName() {
		return electionName;
	}

	public void setElectionName(String electionName) {
		this.electionName = electionName;
	}

	public int getTotalVotes() {
		return totalVotes;
	}

	public void setTotalVotes(int totalVotes) {
		this.totalVotes = totalVotes;
	}

	public Candidate getWinner() {
		return winner;
	}

	public void setWinner(Candidate winner) {
		this.winner = winner;
	}

	@Override
	public String toString() {
		return "ElectionResult [id=" + id + ", electionName=" + electionName + ", totalVotes=" + totalVotes
				+ ", winner=" + winner + "]";
	}
	
	
}
