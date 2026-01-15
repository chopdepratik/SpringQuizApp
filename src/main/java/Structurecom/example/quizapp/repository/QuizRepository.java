package Structurecom.example.quizapp.repository;

import Structurecom.example.quizapp.model.QuizQuestion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class QuizRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    public  QuizRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate=jdbcTemplate;
    }

    public boolean addQuestion(QuizQuestion question){
        try {
            System.out.println(question+"from repo");
            jdbcTemplate.update("INSERT INTO quiz_question (question, option_a, option_b, option_c,option_d,correct_option) VALUES(?,?,?,?,?,?)", question.getQuestion(),question.getOptionA(),question.getOptionB(),question.getOptionC(),question.getOptionD(),question.getCorrectOption());
            return true;
        }catch (RuntimeException e){
            System.out.println(e);
        }
       return true;
    }

    public List<QuizQuestion> getQuestion(){
        try {
            System.out.println("inside the repo");

            List<QuizQuestion> questions = jdbcTemplate.query(
                    "SELECT question, option_a, option_b, option_c, option_d FROM quiz_question",
                    (rs, rowNum) -> {
                        QuizQuestion q = new QuizQuestion();
                        q.setQuestion(rs.getString("question"));
                        q.setOptionA(rs.getString("option_a"));
                        q.setOptionB(rs.getString("option_b"));
                        q.setOptionC(rs.getString("option_c"));
                        q.setOptionD(rs.getString("option_d"));
                        return q;
                    }
            );

            return questions;

        } catch (RuntimeException e){
            System.out.println(e);
        }

        return null;
    }


    public List<String> getCorrectAnswers() {
        try {
            String sql = "SELECT correct_option FROM quiz_question";

            return jdbcTemplate.query(sql, (rs, rowNum) ->
                    rs.getString("correct_option")
            );

        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch correct answers", e);
        }
    }


}
