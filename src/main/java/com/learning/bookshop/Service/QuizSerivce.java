package com.learning.bookshop.Service;

import com.learning.bookshop.DAO.QuestionDAO;
import com.learning.bookshop.DAO.QuizDao;
import com.learning.bookshop.Model.QuestWrapper;
import com.learning.bookshop.Model.Question;
import com.learning.bookshop.Model.Quiz;
import com.learning.bookshop.Model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizSerivce {
  @Autowired
  QuizDao quizDao;
  @Autowired
  QuestionDAO questionDao;

  public ResponseEntity<String> CreateQuiz(String title, Integer numQ) {
    try {
      List<Question> questions = questionDao.findRandomQuestionsByTitle(title, numQ);
      Quiz quiz = new Quiz();
      quiz.setTitle(title);
      quiz.setQuestions(questions);
      quizDao.save(quiz);
      return new ResponseEntity<>("Success", HttpStatus.CREATED);
    } catch (Exception e) {
      e.printStackTrace();
      return new ResponseEntity<>("Internal SErver error", HttpStatus.BAD_REQUEST);
    }
  }

  public ResponseEntity<List<QuestWrapper>> getQuizQuestions(Integer id) {
    Optional<Quiz> quiz = quizDao.findById(id);
    List<Question> questionsFromDB = quiz.get().getQuestions();
    List<QuestWrapper> questionForUser = new ArrayList<>();
    for (Question q : questionsFromDB) {
      QuestWrapper qw = new QuestWrapper(q.getId(), q.getQuestion(), q.getOption_a(), q.getOption_b(), q.getOption_c(),
          q.getOption_d());
      questionForUser.add(qw);
    }

    return new ResponseEntity<>(questionForUser, HttpStatus.OK);
  }

  public ResponseEntity<Integer> caclulateResult(Integer id, List<Response> responses) {
    Quiz quiz = quizDao.findById(id).get();
    List<Question> questions = quiz.getQuestions();
    int right = 0;
    int i = 0;
    for (Response response : responses) {
      if (response.getResponse().equals(questions.get(i).getCorrect_answer())) {
        right++;

      }

      i++;

    }

    return new ResponseEntity<>(right, HttpStatus.OK);

  }
}
