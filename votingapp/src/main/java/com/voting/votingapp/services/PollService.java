package com.voting.votingapp.services;

import com.voting.votingapp.model.OptionVote;
import com.voting.votingapp.model.Poll;
import org.springframework.stereotype.Service;
import com.voting.votingapp.repositories.PollRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PollService {

    private final PollRepository pollRepository;

    public PollService(PollRepository pollRepository) {
        this.pollRepository = pollRepository;
    }


    public Poll createPoll(Poll poll) {
        return pollRepository.save(poll);
    }

    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

    public Optional<Poll> getPollById(Long id) {
        return pollRepository.findById(id);
    }

    public void vote(Long pollId, int optionIndex) {
        //1. Get Poll from DB
        Poll poll = pollRepository.findById(pollId).orElseThrow( () -> new RuntimeException("Poll not found"));

        //2. Get ALL Options
        List<OptionVote> options = poll.getOptions();


        // 3. if index for vote is not valid, throw error
        if(optionIndex < 0 || optionIndex >= options.size()){
            throw new IllegalArgumentException("Invalid option index");
        }

        //4. Get Selected Option
        OptionVote selectedOption = options.get(optionIndex);


        //5. Increment vote for selected option
        selectedOption.setVoteCount(selectedOption.getVoteCount() + 1);


        //6. save incremented option into the database
        pollRepository.save(poll);

    }
}
