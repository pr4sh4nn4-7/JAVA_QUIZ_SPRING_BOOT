package com.learning.bookshop.Controller;

import com.learning.bookshop.Model.QuestWrapper;
import com.learning.bookshop.Model.Question;
import com.learning.bookshop.Model.Quiz;
import com.learning.bookshop.Model.Response;
import com.learning.bookshop.Service.QuizSerivce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {
    @Autowired
    QuizSerivce quizService;
@PostMapping("create")
public ResponseEntity<String> createQuiz(@RequestParam String topic,@RequestParam Integer numQ){
return quizService.CreateQuiz(topic,numQ);

}
@GetMapping("get/{id}")
    public ResponseEntity<List<QuestWrapper>> fetchQuizQuestion(@PathVariable Integer id){
return quizService.getQuizQuestions(id);
}

@GetMapping("submit/{id}")
public ResponseEntity<Integer> checkAnswer(@PathVariable Integer id,@RequestBody List<Response> response){
return quizService.caclulateResult(id,response);
}
}
