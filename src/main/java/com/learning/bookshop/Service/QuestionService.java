package com.learning.bookshop.Service;

import com.learning.bookshop.DAO.QuestionDAO;
import com.learning.bookshop.Model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService
{
    @Autowired
    QuestionDAO questiondao;
public ResponseEntity<List<Question>> getAllQuestions(){
try{
    return new ResponseEntity<>(questiondao.findAll(),HttpStatus.OK);

}catch (Exception e){
    e.printStackTrace();
    return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
}
}

    public ResponseEntity<List<Question>> getQuestionsByTopic(String topic) {
        try{
            return new ResponseEntity<>(questiondao.findByTopic(topic),HttpStatus.OK);

        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
        }
}


    public ResponseEntity<String> addQuestion(Question question) {
    try{
        questiondao.save(question);
        return new ResponseEntity<>("success",HttpStatus.CREATED);

    }catch (Exception e){
        e.printStackTrace();
        return new ResponseEntity<>("Internal Server Error",HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
}
