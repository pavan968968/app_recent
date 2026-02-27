package com.example.mainactivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {

    EditText loginUsername, loginPassword;
    Button loginButton;
    TextView signupRedirectText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        loginUsername = findViewById(R.id.login_username);
        loginPassword = findViewById(R.id.login_password);
        loginButton = findViewById(R.id.login_button);
        signupRedirectText = findViewById(R.id.signupRedirectText);

        loginButton.setOnClickListener(view -> {
            // TEMPORARY: Always navigate to Board regardless of input
            navigateToBoard();
        });

        signupRedirectText.setOnClickListener(view -> {
            startActivity(new Intent(Login.this, Signup.class));
        });
    }

    private void navigateToBoard() {
        // Show a toast message
        Toast.makeText(this, "Login Successful! (Temporary bypass)", Toast.LENGTH_SHORT).show();

        // Navigate to Board (main dashboard)
        Intent intent = new Intent(Login.this, Board.class);

        // Pass dummy user data
        intent.putExtra("name", "Demo User");
        intent.putExtra("email", "demo@example.com");
        intent.putExtra("username", "demouser");
        intent.putExtra("password", "password");

        startActivity(intent);
        finish();
    }
}