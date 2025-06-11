package com.example.qrbillgenerator;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainActivity1 extends AppCompatActivity {
    Button b;
    EditText e1;
    EditText e2;
    Dbhelper db;
    String email, pass;
    TextView t;
    boolean isPasswordVisible = false;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main1);

        db = new Dbhelper(this);
        b = findViewById(R.id.btn);
        e1 = findViewById(R.id.e1);
        e2 = findViewById(R.id.e2);
        t = findViewById(R.id.t3);

        e2.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                final int DRAWABLE_RIGHT = 2;
                if (event.getAction() == MotionEvent.ACTION_UP) {
                    if (event.getRawX() >= (e2.getRight() - e2.getCompoundDrawables()[DRAWABLE_RIGHT].getBounds().width())) {
                        if (isPasswordVisible) {
                            e2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            e2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.baseline_lock_outline_24, 0, R.drawable.baseline_visibility_off_24, 0);
                        } else {
                            e2.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                            e2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.baseline_lock_outline_24, 0, R.drawable.baseline_visibility_24, 0);
                        }
                        isPasswordVisible = !isPasswordVisible;
                        e2.setSelection(e2.getText().length()); // Move cursor to the end
                        return true;
                    }
                }
                return false;
            }
        });

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                email = e1.getText().toString();
                pass = e2.getText().toString();

                if (email.isEmpty()) {
                    e1.setError("Email is required");
                    e1.requestFocus();
                    return;
                }
                if (!isValidEmail(email)) {
                    e1.setError("Invalid Email");
                    e1.requestFocus();
                    return;
                }
                if (pass.isEmpty()) {
                    e2.setError("Password is required");
                    e2.requestFocus();
                    return;
                }
                if (pass.length() < 8) {
                    e2.setError("Password should be more than 8 characters");
                    e2.requestFocus();
                    return;
                }
                selectUser();
            }
        });

        t.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getApplicationContext(), Registration.class);
                startActivity(i);
            }
        });
    }

    public void selectUser() {
        User u = db.getUser(email, pass);
        if (u != null && u.getEmail().equals(email) && u.getPass().equals(pass)) {
            db.saveLoggedInUserId(MainActivity1.this, u.getId());
            Intent i = new Intent(getApplicationContext(), Dashboard.class);
            startActivity(i);
        } else {
            Toast.makeText(this, "Invalid Email or Password", Toast.LENGTH_SHORT).show();
        }
    }
    private boolean isValidEmail(String email) {
        String emailPattern = "^[A-Za-z0-9+-,-]+@[A-Za-z0-9,-]+\\.[A-Za-z]{2,}$";
        Pattern pattern = Pattern.compile(emailPattern);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }
}
