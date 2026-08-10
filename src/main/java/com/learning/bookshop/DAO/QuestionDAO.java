package com.learning.bookshop.DAO;

import com.learning.bookshop.Model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDAO extends JpaRepository<Question,Integer> {
  List<Question> findByTopic(String topic);
  @Query(value = "SELECT * FROM java_quiz_questions q WHERE q.topic = :topic ORDER BY RANDOM() LIMIT :numQ", nativeQuery = true)
  List<Question> findRandomQuestionsByTitle(@Param("topic") String topic, @Param("numQ") Integer numQ);}
