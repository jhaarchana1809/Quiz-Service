package com.archana.model;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import lombok.Data;

@Entity
@Data
public class Quiz {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "quizSeq")
	@SequenceGenerator(
			name ="quizSeq",
			sequenceName = "quizSeq",
			allocationSize = 1)
	private Integer id;
	private String title;
	
	@ElementCollection
	private List<Integer> questionsId;

}
