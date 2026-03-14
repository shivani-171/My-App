package com.example.myapp;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    // 5 Button Features
    private Button btnToast, btnNext, btnChangeText, btnDialog, btnCount;
    private TextView txtMessage, txtCounter;
    private int count = 0;

    // Message Saver Features
    private EditText etMessage;
    private Button btnSaveMessage;
    private TextView tvSavedMessage;
    private static final String PREFS_NAME = "MyPrefsFile";
    private static final String KEY_MESSAGE = "saved_message";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- Initialize 5 Button Features ---
        btnToast = findViewById(R.id.btnToast);
        btnNext = findViewById(R.id.btnNext);
        btnChangeText = findViewById(R.id.btnChangeText);
        btnDialog = findViewById(R.id.btnDialog);
        btnCount = findViewById(R.id.btnCount);
        txtMessage = findViewById(R.id.txtMessage);
        txtCounter = findViewById(R.id.txtCounter);

        // --- Initialize Message Saver Features ---
        etMessage = findViewById(R.id.etMessage);
        btnSaveMessage = findViewById(R.id.btnSaveMessage);
        tvSavedMessage = findViewById(R.id.tvSavedMessage);

        // Load saved message initially
        SharedPreferences settings = getSharedPreferences(PREFS_NAME, 0);
        String savedMessage = settings.getString(KEY_MESSAGE, "No message saved yet.");
        tvSavedMessage.setText(savedMessage);

        // Live Preview: Update the TextView as you type
        etMessage.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() > 0) {
                    tvSavedMessage.setText(s.toString());
                } else {
                    // Fallback to saved message if input is cleared
                    tvSavedMessage.setText(settings.getString(KEY_MESSAGE, "No message saved yet."));
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // --- Set Listeners for 5 Button Features ---
        btnToast.setOnClickListener(v -> Toast.makeText(MainActivity.this, "Button Clicked!", Toast.LENGTH_SHORT).show());

        btnNext.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intent);
        });

        btnChangeText.setOnClickListener(v -> txtMessage.setText("Text Changed!"));

        btnDialog.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setTitle("Message");
            builder.setMessage("Button Clicked!");
            builder.setPositiveButton("OK", null);
            builder.show();
        });

        btnCount.setOnClickListener(v -> {
            count++;
            txtCounter.setText("Clicks: " + count);
        });

        // --- Set Listener for Save Button ---
        btnSaveMessage.setOnClickListener(v -> {
            String message = etMessage.getText().toString().trim();
            if (!message.isEmpty()) {
                SharedPreferences.Editor editor = settings.edit();
                editor.putString(KEY_MESSAGE, message);
                editor.apply();
                tvSavedMessage.setText(message); // Finalize the display
                Toast.makeText(MainActivity.this, "Message Saved Permanently!", Toast.LENGTH_SHORT).show();
                etMessage.clearFocus(); // Optional: clear focus after save
            } else {
                Toast.makeText(MainActivity.this, "Please enter a message to save", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
