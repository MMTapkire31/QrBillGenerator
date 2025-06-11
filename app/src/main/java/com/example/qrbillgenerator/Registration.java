package com.example.qrbillgenerator;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Registration extends AppCompatActivity {
    EditText e1, e2;
    EditText passwordField, confirmPasswordField;

    Button b1;
    Dbhelper db;
    User u;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registration);
        e1 = findViewById(R.id.e1);
        e2 = findViewById(R.id.e2);
        passwordField = findViewById(R.id.e3);
        confirmPasswordField = findViewById(R.id.e4);
        b1 = findViewById(R.id.btn);
        db = new Dbhelper(this);
        u = new User();

        // Set the toggle password visibility listener
        setupPasswordToggle(passwordField);
        setupPasswordToggle(confirmPasswordField);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validRegistration();
                insertdata(v);
            }
        });
    }

    private void setupPasswordToggle(final EditText editText) {
        editText.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                final int DRAWABLE_RIGHT = 2;
                if (event.getAction() == MotionEvent.ACTION_UP) {
                    if (event.getRawX() >= (editText.getRight() - editText.getCompoundDrawables()[DRAWABLE_RIGHT].getBounds().width())) {
                        // Toggle password visibility
                        if (editText.getTransformationMethod() instanceof PasswordTransformationMethod) {
                            editText.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                            editText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.baseline_visibility_24, 0);
                        } else {
                            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            editText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.baseline_visibility_off_24, 0);
                        }
                        return true;
                    }
                }
                return false;
            }
        });
    }

    private void validRegistration() {
        String username = e1.getText().toString().trim();
        String email = e2.getText().toString().trim();
        String password = passwordField.getText().toString().trim();
        String confirmPassword = confirmPasswordField.getText().toString().trim();

        if (username.isEmpty()) {
            e1.setError("Username is required");
            e1.requestFocus();
            return;
        }
        if (email.isEmpty()) {
            e2.setError("Email is required");
            e2.requestFocus();
            return;
        }
        if (!isValidEmail(email)) {
            e2.setError("Invalid Email");
            e2.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            passwordField.setError("Password is required");
            passwordField.requestFocus();
            return;
        }
        if (password.length() < 8) {
            passwordField.setError("Password must be at least 8 characters");
            passwordField.requestFocus();
            return;
        }
        if (!isValidPassword(password)) {
            passwordField.setError("Password should contain special symbols, numbers, etc.");
            passwordField.requestFocus();
            return;
        }
        if (confirmPassword.isEmpty()) {
            confirmPasswordField.setError("Enter password to confirm it");
            confirmPasswordField.requestFocus();
            return;
        }
        if (!password.equals(confirmPassword)) {
            confirmPasswordField.setError("Passwords do not match");
            confirmPasswordField.requestFocus();
            return;
        }

        Intent i = new Intent(Registration.this, Dashboard.class);
        startActivity(i);
    }

    private void insertdata(View v) {
        // Insert the user data
        long userId = db.insertUser(new User(e1.getText().toString(), e2.getText().toString(), confirmPasswordField.getText().toString()));
        // Save the inserted user ID in SharedPreferences
        db.saveLoggedInUserId(this, (int) userId);
    }

    private boolean isValidEmail(String email) {
        String emailPattern = "^[A-Za-z0-9+-,-]+@[A-Za-z0-9,-]+\\.[A-Za-z]{2,}$";
        Pattern pattern = Pattern.compile(emailPattern);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    private boolean isValidPassword(String pass) {
        String pattern = "(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*_=+-]).{8,16}";
        Pattern p = Pattern.compile(pattern);
        Matcher m = p.matcher(pass);
        return m.matches();
    }
}
