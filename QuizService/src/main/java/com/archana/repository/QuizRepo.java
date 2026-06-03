package com.archana.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.archana.model.Quiz;
@Repository
public interface QuizRepo extends JpaRepository<Quiz, Integer>{

}
