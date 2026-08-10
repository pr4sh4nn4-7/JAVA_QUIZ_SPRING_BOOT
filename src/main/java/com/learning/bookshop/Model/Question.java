package com.learning.bookshop.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "java_quiz_questions")

public class Question
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String question;
    private String option_a;
    private String option_b;
    private String option_c;
    private String option_d;
    private String correct_answer;
    private String difficulty;
    private String topic;
            ;
}
