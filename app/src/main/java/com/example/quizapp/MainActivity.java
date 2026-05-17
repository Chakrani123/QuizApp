package com.example.quizapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView question, result;
    RadioButton option1, option2, option3, option4;
    RadioGroup radioGroup;
    Button nextBtn;

    String questions[] = {
            "What is the capital of Pakistan?",
            "Which language is used in Android?",
            "2 + 2 = ?"

    };

    String answers[] = {
            "Islamabad",
            "Java",
            "4",

    };

    String options[][] = {
            {"Karachi", "Lahore", "Islamabad", "Peshawar"},
            {"Python", "Java", "C++", "PHP"},
            {"3", "4", "5", "6"}
    };

    int currentQuestion = 0;
    int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        question = findViewById(R.id.question);
        result = findViewById(R.id.result);

        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);

        radioGroup = findViewById(R.id.radioGroup);

        nextBtn = findViewById(R.id.nextBtn);

        loadQuestion();

        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int selectedId = radioGroup.getCheckedRadioButtonId();

                if(selectedId == -1){
                    result.setText("Please select an answer");
                    return;
                }

                RadioButton selectedOption = findViewById(selectedId);

                String selectedAnswer = selectedOption.getText().toString();

                if(selectedAnswer.equals(answers[currentQuestion])){
                    score++;
                }

                currentQuestion++;

                if(currentQuestion < questions.length){
                    loadQuestion();
                }
                else{
                    question.setText("Quiz Finished!");
                    radioGroup.setVisibility(View.GONE);
                    nextBtn.setVisibility(View.GONE);

                    result.setText("Your Score = " + score + "/" + questions.length);
                }
            }
        });
    }

    void loadQuestion(){

        question.setText(questions[currentQuestion]);

        option1.setText(options[currentQuestion][0]);
        option2.setText(options[currentQuestion][1]);
        option3.setText(options[currentQuestion][2]);
        option4.setText(options[currentQuestion][3]);

        radioGroup.clearCheck();

        result.setText("");
    }
}