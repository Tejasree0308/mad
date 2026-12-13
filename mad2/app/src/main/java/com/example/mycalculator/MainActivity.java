package com.example.mycalculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.math.BigDecimal;

public class MainActivity extends AppCompatActivity {

    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, b0;
    Button bslash, bstar, bsub, badd, breset, bequal, bdot;

    EditText bedit;

    private double v1 = 0.0;
    private String operator = "";
    private boolean isResultDisplayed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {
                    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );
                    return insets;
                }
        );

        bedit = findViewById(R.id.bedit);
        b1 = findViewById(R.id.b1);
        b2 = findViewById(R.id.b2);
        b3 = findViewById(R.id.b3);
        b4 = findViewById(R.id.b4);
        b5 = findViewById(R.id.b5);
        b6 = findViewById(R.id.b6);
        b7 = findViewById(R.id.b7);
        b8 = findViewById(R.id.b8);
        b9 = findViewById(R.id.b9);
        b0 = findViewById(R.id.b0);
        badd = findViewById(R.id.badd);
        bsub = findViewById(R.id.bsub);
        bstar = findViewById(R.id.bstar);
        bslash = findViewById(R.id.bslash);
        bequal = findViewById(R.id.bequal);
        breset = findViewById(R.id.breset);
        bdot = findViewById(R.id.bdot);

        b1.setOnClickListener(v -> appendDigit("1"));
        b2.setOnClickListener(v -> appendDigit("2"));
        b3.setOnClickListener(v -> appendDigit("3"));
        b4.setOnClickListener(v -> appendDigit("4"));
        b5.setOnClickListener(v -> appendDigit("5"));
        b6.setOnClickListener(v -> appendDigit("6"));
        b7.setOnClickListener(v -> appendDigit("7"));
        b8.setOnClickListener(v -> appendDigit("8"));
        b9.setOnClickListener(v -> appendDigit("9"));
        b0.setOnClickListener(v -> appendDigit("0"));

        bdot.setOnClickListener(v -> appendDot());

        badd.setOnClickListener(v -> setOperator("+"));
        bsub.setOnClickListener(v -> setOperator("-"));
        bstar.setOnClickListener(v -> setOperator("*"));
        bslash.setOnClickListener(v -> setOperator("/"));

        bequal.setOnClickListener(v -> calculate());
        breset.setOnClickListener(v -> clear());
    }

    private void appendDigit(String digit) {
        String current = bedit.getText().toString();
        if (isResultDisplayed || "Error".equals(current)) {
            bedit.setText(digit);
            isResultDisplayed = false;
        } else {
            bedit.append(digit);
        }
    }

    private void appendDot() {
        String current = bedit.getText().toString();
        if (isResultDisplayed || "Error".equals(current)) {
            bedit.setText("0.");
            isResultDisplayed = false;
            return;
        }
        if (!current.contains(".")) {
            if (current.isEmpty()) {
                bedit.setText("0.");
            } else {
                bedit.append(".");
            }
        }
    }

    private void setOperator(String op) {
        String text = bedit.getText().toString();
        if (text.isEmpty() || "Error".equals(text)) {
            return;
        }

        if (!operator.isEmpty() && !isResultDisplayed) {
            calculate();
            text = bedit.getText().toString();
            if ("Error".equals(text)) {
                return;
            }
        }

        try {
            v1 = Double.parseDouble(text);
            operator = op;
            bedit.setText("");
            isResultDisplayed = false;
        } catch (NumberFormatException e) {
            bedit.setText("Error");
            operator = "";
            isResultDisplayed = true;
        }
    }

    private void calculate() {
        String text = bedit.getText().toString();
        if (text.isEmpty() || operator.isEmpty() || "Error".equals(text)) {
            return;
        }

        double v2;
        try {
            v2 = Double.parseDouble(text);
        } catch (NumberFormatException e) {
            bedit.setText("Error");
            operator = "";
            isResultDisplayed = true;
            return;
        }

        double answer;
        switch (operator) {
            case "+":
                answer = v1 + v2;
                break;
            case "-":
                answer = v1 - v2;
                break;
            case "*":
                answer = v1 * v2;
                break;
            case "/":
                if (v2 == 0.0) {
                    bedit.setText("Error");
                    operator = "";
                    isResultDisplayed = true;
                    return;
                }
                answer = v1 / v2;
                break;
            default:
                return;
        }

        bedit.setText(formatResult(answer));
        v1 = answer;
        operator = "";
        isResultDisplayed = true;
    }

    private String formatResult(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return "Error";
        }
        BigDecimal bd = BigDecimal.valueOf(value).stripTrailingZeros();
        return bd.toPlainString();
    }

    private void clear() {
        bedit.setText("");
        v1 = 0.0;
        operator = "";
        isResultDisplayed = false;
    }
}