package com.app.wattmeter;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextWatts, editTextHours;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textWattMeterResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextWatts = findViewById(R.id.editTextWatts);
        editTextHours = findViewById(R.id.editTextHours);
        btnCalculate = findViewById(R.id.btnCalculateWatt);
        btnCopy = findViewById(R.id.btnCopyWatt);
        btnShare = findViewById(R.id.btnShareWatt);
        btnReset = findViewById(R.id.btnResetWatt);
        resultCard = findViewById(R.id.resultCardWattMeter);
        textWattMeterResult = findViewById(R.id.textWattMeterResult);

        resultCard.setVisibility(View.VISIBLE);
        textWattMeterResult.setText("Energy usage will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateUsage();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateUsage() {
        String wattStr = editTextWatts.getText().toString().trim();
        String hourStr = editTextHours.getText().toString().trim();

        if (wattStr.isEmpty() || hourStr.isEmpty()) {
            Toast.makeText(this, "Enter watt and hours.", Toast.LENGTH_SHORT).show();
            return;
        }

        double watts, hours;
        try {
            watts = Double.parseDouble(wattStr.replaceAll("[^0-9.]", ""));
            hours = Double.parseDouble(hourStr.replaceAll("[^0-9.]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        double energy = watts * hours;
        resultText = String.format("Energy used: %.2f Wh", energy);
        textWattMeterResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("WattMeter Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextWatts.setText("");
        editTextHours.setText("");
        resultText = "";
        textWattMeterResult.setText("Energy usage will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}