package com.voting.votingapp.model;
// model or entity both are use for same purpose

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Poll {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String question;

    @ElementCollection
    private List<OptionVote> options= new ArrayList<>();


//    @ElementCollection
//    private List<Long> votes = new ArrayList<>();
}
