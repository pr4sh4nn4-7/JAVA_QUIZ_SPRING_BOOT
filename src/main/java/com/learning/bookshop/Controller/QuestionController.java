package com.learning.bookshop.Controller;

import com.learning.bookshop.Model.Question;
import com.learning.bookshop.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {
    @Autowired
    QuestionService questionService;
@GetMapping("allquestions")
    public ResponseEntity<List<Question>> getAllquestions(){
    return questionService.getAllQuestions();
}
@GetMapping("topic/{topic}")
    public ResponseEntity<List<Question>> getQuestionByTopic(@PathVariable String topic){
  return questionService.getQuestionsByTopic(topic);
}
@PostMapping("add")
    public ResponseEntity<String> addQuestions(@RequestBody Question question){
    return questionService.addQuestion(question);

}

}
