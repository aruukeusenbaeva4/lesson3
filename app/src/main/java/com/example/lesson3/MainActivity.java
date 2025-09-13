package com.example.lesson3;

import static com.example.lesson3.R.id.btn_four;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.transition.TransitionValues;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    private TextView textView;
    private int x, y;
    private boolean isOperationClick;
    private String operationName;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textView = findViewById(R.id.text_view);

        initListeners();

    }

    private void initListeners() {
        findViewById(R.id.btn_one).setOnClickListener(this::onNumberClick);

        findViewById(R.id.btn_two).setOnClickListener(view -> {
            onNumberClick(view);

        });
        findViewById(R.id.btn_three).setOnClickListener(view -> {
            onNumberClick(view);

        });
        findViewById(R.id.btn_four).setOnClickListener(view -> {
            onNumberClick(view);

        });
        findViewById(R.id.btn_five).setOnClickListener(view -> {
            onNumberClick(view);

        });
        findViewById(R.id.btn_six).setOnClickListener(view -> {
            onNumberClick(view);

        });
        findViewById(R.id.btn_seven).setOnClickListener(view -> {
            onNumberClick(view);

        });
        findViewById(R.id.btn_eight).setOnClickListener(view -> {
            onNumberClick(view);

        });
        findViewById(R.id.btn_nine).setOnClickListener(view -> {
            onNumberClick(view);

        });
        findViewById(R.id.btn_zero).setOnClickListener(view -> {
            onNumberClick(view);

        });
        findViewById(R.id.btn_clear).setOnClickListener(view -> {
            onNumberClick(view);

        });
        findViewById(R.id.btn_addition).setOnClickListener(view -> {
            onOperationClick(view);

        });
        findViewById(R.id.btn_substraction).setOnClickListener(view -> {
            onOperationClick(view);

        });
        findViewById(R.id.btn_multiplication).setOnClickListener(view -> {
            onOperationClick(view);

        });
        findViewById(R.id.btn_division).setOnClickListener(view -> {
            onOperationClick(view);

        });
        findViewById(R.id.btn_equal).setOnClickListener(view -> {
            onOperationClick(view);

        });
    }

    private void onNumberClick(View view) {
        String text = ((MaterialButton) view).getText().toString();
        if (text.equals("AC")) {
            x = 0;
            y = 0;
            textView.setText("0");
        } else if (textView.getText().toString().equals("0") || isOperationClick) {
            textView.setText(text);
        } else {
            textView.append(text);
        }
        isOperationClick = false;
    }


    private void onOperationClick(View view) {
        if (view.getId() == R.id.btn_addition) {
            operationName = "add";
            x = Integer.parseInt(textView.getText().toString());
        } else if (view.getId() == R.id.btn_substraction) {
            operationName = "sub";
            x = Integer.parseInt(textView.getText().toString());
        } else if (view.getId() == R.id.btn_multiplication) {
            operationName = "mul";
            x = Integer.parseInt(textView.getText().toString());
        } else if (view.getId() == R.id.btn_division) {
            operationName = "div";
            x = Integer.parseInt(textView.getText().toString());
        } else if (view.getId() == R.id.btn_equal) {
            y = Integer.parseInt(textView.getText().toString());

            int result = 0;
            if ("add".equals(operationName)) {
                result = x + y;
            } else if ("sub".equals(operationName)) {
                result = x - y;
            } else if ("mul".equals(operationName)) {
                result = x * y;
            } else if ("div".equals(operationName)) {
                if (y != 0) {
                    result = x / y;
                } else {
                    textView.setText("Error");
                    return;
                }
            }
            textView.setText(String.valueOf(result));
        }

        isOperationClick = true;
    }
}