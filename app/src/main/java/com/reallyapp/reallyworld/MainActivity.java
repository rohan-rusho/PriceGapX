package com.reallyapp.reallyworld;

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
import android.content.Intent;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextOldPrice, editTextNewPrice;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextOldPrice = findViewById(R.id.editTextOldPrice);
        editTextNewPrice = findViewById(R.id.editTextNewPrice);
        btnCalculate = findViewById(R.id.btnCalculatePriceGap);
        btnCopy = findViewById(R.id.btnCopyPriceGap);
        btnShare = findViewById(R.id.btnSharePriceGap);
        btnReset = findViewById(R.id.btnResetPriceGap);
        resultCard = findViewById(R.id.resultCardPriceGapX);
        textResult = findViewById(R.id.textPriceGapResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculatePriceGap());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculatePriceGap() {
        String oldStr = editTextOldPrice.getText().toString().trim();
        String newStr = editTextNewPrice.getText().toString().trim();

        if (oldStr.isEmpty() || newStr.isEmpty()) {
            Toast.makeText(this, "Enter both prices.", Toast.LENGTH_SHORT).show();
            return;
        }

        double oldPrice, newPrice;
        try {
            oldPrice = Double.parseDouble(oldStr.replaceAll("[^0-9.\\-]", ""));
            newPrice = Double.parseDouble(newStr.replaceAll("[^0-9.\\-]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (oldPrice == 0) {
            Toast.makeText(this, "Old Price cannot be zero.", Toast.LENGTH_SHORT).show();
            return;
        }

        double changePercent = ((newPrice - oldPrice) / oldPrice) * 100.0;
        DecimalFormat df = new DecimalFormat("#.##");
        resultText = "Change = " + df.format(changePercent) + "%";
        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("PriceGapX Result", resultText);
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
        editTextOldPrice.setText("");
        editTextNewPrice.setText("");
        resultText = "";
        textResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}