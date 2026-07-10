package ch.ilv.voteapp.entity.electionresult;

import ch.ilv.voteapp.entity.Election;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class ElectionResult {

    @Id
    @GeneratedValue
    private Long id;
    @OneToOne(optional = false)
    @JoinColumn(name = "election_id")
    private Election election;
    private String title;
    private int votes;
    @JsonProperty("amount_female")
    private int amountFemale;
    @JsonProperty("amount_male")
    private int amountMale;
    private Result result;
    

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Election getElection() {
		return election;
	}

	public void setElection(Election election) {
		this.election = election;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getVotes() {
		return votes;
	}

	public void setVotes(int votes) {
		this.votes = votes;
	}

	public int getAmountFemale() {
		return amountFemale;
	}

	public void setAmountFemale(int amountFemale) {
		this.amountFemale = amountFemale;
	}

	public int getAmountMale() {
		return amountMale;
	}

	public void setAmountMale(int amountMale) {
		this.amountMale = amountMale;
	}

	public Result getResult() {
		return result;
	}

	public void setResult(Result result) {
		this.result = result;
	}

	public ElectionResult() {
    }

    public ElectionResult(Election election, String title, int votes, int amountFemale, int amountMale, Result result) {
        this.election = election;
        this.title = title;
        this.votes = votes;
        this.amountFemale = amountFemale;
        this.amountMale = amountMale;
        this.result = result;
    }
}
