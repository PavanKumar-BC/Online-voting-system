package ch.ilv.voteapp.entity.vote;

import ch.ilv.voteapp.entity.Election;
import ch.ilv.voteapp.entity.person.Person;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
public class Vote {

    @Id
    @GeneratedValue
    private Long id;
    @ManyToOne(optional = false)
    @JoinColumn(name = "election_id")
    private Election election;
    @OneToOne(optional = false)
    @JoinColumn(name = "person_id")
    private Person person;
    @JsonProperty("voted_for")
    private VotedFor votedFor;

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

	public Person getPerson() {
		return person;
	}

	public void setPerson(Person person) {
		this.person = person;
	}

	public VotedFor getVotedFor() {
		return votedFor;
	}

	public void setVotedFor(VotedFor votedFor) {
		this.votedFor = votedFor;
	}

	public Vote() {
    }

    public Vote(Election election, Person person, VotedFor votedFor) {
        this.election = election;
        this.person = person;
        this.votedFor = votedFor;
    }
}
