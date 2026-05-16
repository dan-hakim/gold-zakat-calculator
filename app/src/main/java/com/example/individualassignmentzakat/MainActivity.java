package com.example.individualassignmentzakat; // Ensure this matches your project package name

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etWeight, etGoldValue;
    private RadioGroup rgGoldType;
    private RadioButton rbKeep;
    private Button btnCalculate;
    private TextView tvTotalValue, tvPayableValue, tvTotalZakat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Fix for physical phones to prevent layout from sticking to the absolute edges
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.KITKAT) {
            View rootLayout = findViewById(android.R.id.content);
            androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(rootLayout, (v, insets) -> {
                androidx.core.graphics.Insets systemBars = insets.getInsets(
                        androidx.core.view.WindowInsetsCompat.Type.systemBars()
                );
                // Apply the phone's system safe-zone padding to the layout
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        // Initialize UI components from layout
        etWeight = findViewById(R.id.etWeight);
        etGoldValue = findViewById(R.id.etGoldValue);
        rgGoldType = findViewById(R.id.rgGoldType);
        rbKeep = findViewById(R.id.rbKeep);
        btnCalculate = findViewById(R.id.btnCalculate);

        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvPayableValue = findViewById(R.id.tvPayableValue);
        tvTotalZakat = findViewById(R.id.tvTotalZakat);

        // Click listener for the Calculate button
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateZakat();
            }
        });
    }

    private void calculateZakat() {
        // Input Validation (Error Messages)
        String weightStr = etWeight.getText().toString().trim();
        String valueStr = etGoldValue.getText().toString().trim();

        if (weightStr.isEmpty()) {
            etWeight.setError(getString(R.string.error_empty_weight));
            etWeight.requestFocus();
            return;
        }

        if (valueStr.isEmpty()) {
            etGoldValue.setError(getString(R.string.error_empty_value));
            etGoldValue.requestFocus();
            return;
        }

        // Parse inputs to numerical values
        double weight = Double.parseDouble(weightStr);
        double goldValue = Double.parseDouble(valueStr);

        // Determine Uruf (X) based on Selection Widget choice
        double uruf = rbKeep.isChecked() ? 85.0 : 200.0;

        // Core Mathematical Logic
        double totalValue = weight * goldValue;

        // Calculate the net weight liable for zakat (Weight - Uruf)
        double payableWeight = weight - uruf;

        // If weight is less than or equal to uruf, it shouldn't go negative
        if (payableWeight < 0) {
            payableWeight = 0;
        }

        double zakatPayableValue = payableWeight * goldValue;
        double totalZakat = zakatPayableValue * 0.025;

        // Output Formatting 2 Decimal Places
        tvTotalValue.setText(String.format(Locale.getDefault(), "Total Gold Value: RM%.2f", totalValue));
        tvPayableValue.setText(String.format(Locale.getDefault(), "Zakat Payable Value: RM%.2f", zakatPayableValue));
        tvTotalZakat.setText(String.format(Locale.getDefault(), "Total Zakat: RM%.2f", totalZakat));

        // Notification Message
        String notificationMessage = (totalZakat > 0)
                ? "Calculation completed successfully!"
                : "Calculation complete. Weight is within the allowed Uruf limit (No Zakat due).";

        Toast.makeText(MainActivity.this, notificationMessage, Toast.LENGTH_LONG).show();
    }

    // Inflate the main_menu.xml into the action bar layout container
    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    // Handle menu choices when clicked
    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_share) {
            // Share application source text URL
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            String shareMessage = "Check out my Gold Zakat Calculator application on GitHub: https://github.com/hakimdanialz-create/2024783709_Individual_Assignment_Zakat";
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            startActivity(Intent.createChooser(shareIntent, "Share application link via:"));
            return true;
        }

        else if (id == R.id.action_about) {
            // Jump from MainActivity to AboutActivity
            Intent aboutIntent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(aboutIntent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}