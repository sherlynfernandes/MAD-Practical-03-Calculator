package com.example.practical3_c062;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText display;

    double firstNumber = 0;
    String operator = "";
    boolean newNumber = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);

        int[] numberButtonIds = {
                R.id.button1, R.id.button2, R.id.button3,
                R.id.button4, R.id.button5, R.id.button6,
                R.id.button7, R.id.button8, R.id.button9,
                R.id.button10, R.id.button11, R.id.button12,
                R.id.button13, R.id.button14, R.id.button15,
                R.id.button16
        };

        // Number and operator buttons
        setNumberButton(R.id.button3, "9");
        setNumberButton(R.id.button5, "6");
        setNumberButton(R.id.button6, "7");
        setNumberButton(R.id.button7, "8");
        setNumberButton(R.id.button9, "5");
        setNumberButton(R.id.button10, "4");
        setNumberButton(R.id.button11, "3");
        setNumberButton(R.id.button13, "0");
        setNumberButton(R.id.button14, "1");
        setNumberButton(R.id.button15, "2");

        // Clear button
        Button clear = findViewById(R.id.button2);
        clear.setOnClickListener(v -> {
            display.setText("");
            firstNumber = 0;
            operator = "";
            newNumber = true;
        });

        // Operator buttons
        setOperator(R.id.button4, "+");
        setOperator(R.id.button8, "-");
        setOperator(R.id.button12, "*");
        setOperator(R.id.button16, "/");

        // Equals button
        Button equal = findViewById(R.id.button1);
        equal.setOnClickListener(v -> calculate());
    }

    private void setNumberButton(int id, String value) {
        Button button = findViewById(id);

        button.setOnClickListener(v -> {
            if (newNumber) {
                display.setText(value);
                newNumber = false;
            } else {
                display.append(value);
            }
        });
    }

    private void setOperator(int id, String op) {
        Button button = findViewById(id);

        button.setOnClickListener(v -> {
            String text = display.getText().toString();

            if (text.isEmpty()) return;

            try {
                firstNumber = Double.parseDouble(text);
                operator = op;
                newNumber = true;
            } catch (NumberFormatException e) {
                display.setText("Error");
            }
        });
    }

    private void calculate() {
        String text = display.getText().toString();

        if (text.isEmpty() || operator.isEmpty()) return;

        try {
            double secondNumber = Double.parseDouble(text);
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;

                case "-":
                    result = firstNumber - secondNumber;
                    break;

                case "*":
                    result = firstNumber * secondNumber;
                    break;

                case "/":
                    if (secondNumber == 0) {
                        display.setText("Cannot divide by zero");
                        operator = "";
                        newNumber = true;
                        return;
                    }
                    result = firstNumber / secondNumber;
                    break;
            }

            if (result == (long) result) {
                display.setText(String.valueOf((long) result));
            } else {
                display.setText(String.valueOf(result));
            }

            firstNumber = result;
            operator = "";
            newNumber = true;

        } catch (NumberFormatException e) {
            display.setText("Error");
            operator = "";
            newNumber = true;
        }
    }
}
