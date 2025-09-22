package com.example.a3074_lab_2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.a3074_lab_2.R;

public class MainActivity extends AppCompatActivity {

    private TextView outputLabel;
    private Button addButton;
    private Button subtractButton;
    private Button resetButton;
    private Button stepButton;

    private int currentValue = 0;
    private int stepSize = 1; // Default step size
    private boolean isStepMode = false; // Track if we're in step mode (step by 2)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        initializeViews();

        // Set up button click listeners
        setupButtonListeners();

        // Update display
        updateDisplay();
    }

    private void initializeViews() {
        outputLabel = findViewById(R.id.outputLabel);
        addButton = findViewById(R.id.addButton);
        subtractButton = findViewById(R.id.subtractButton);
        resetButton = findViewById(R.id.resetButton);
        stepButton = findViewById(R.id.stepButton);
    }

    private void setupButtonListeners() {

        // Add button click listener
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentValue += stepSize;
                updateDisplay();
            }
        });

        // Subtract button click listener
        subtractButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentValue -= stepSize;
                updateDisplay();
            }
        });

        // Reset button click listener
        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentValue = 0;
                stepSize = 1;
                isStepMode = false;
                updateDisplay();
                updateStepButtonText();
            }
        });

        // Step button click listener
        stepButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isStepMode) {
                    // Switch back to default behavior (step by 1)
                    stepSize = 1;
                    isStepMode = false;
                } else {
                    // Switch to step by 2 behavior
                    stepSize = 2;
                    isStepMode = true;
                }
                updateStepButtonText();
            }
        });
    }

    private void updateDisplay() {
        outputLabel.setText(String.valueOf(currentValue));
    }

    private void updateStepButtonText() {
        if (isStepMode) {
            stepButton.setText("Step x2");
        } else {
            stepButton.setText("Step x1");
        }
    }
}
