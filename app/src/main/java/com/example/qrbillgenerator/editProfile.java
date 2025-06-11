package com.example.qrbillgenerator;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class editProfile extends AppCompatActivity {
    Dbhelper db;
    User u;
    EditText e1, e2, e3, e4, e5;
    boolean isPasswordVisible3 = false;
    boolean isPasswordVisible4 = false;
    boolean isPasswordVisible5 = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_profile);

        db = new Dbhelper(this);
        e1 = findViewById(R.id.e1);
        e2 = findViewById(R.id.e2);
        e3 = findViewById(R.id.e3);
        e4 = findViewById(R.id.e4);
        e5 = findViewById(R.id.e5);

        // Clear the existing text to show hints
        e1.setText("");
        e2.setText("");

        // Get current user ID
        int userId = db.getLoggedInUserId(this);
        if (userId != -1) {
            u = db.getUserById(userId);
            if (u != null) {
                // Don't set the previous username and email here to show the hints
                // e1.setText(u.getName());
                // e2.setText(u.getEmail());
                // Do not set the password fields for security reasons
            }
        }

        setupPasswordToggle(e3, 3);
        setupPasswordToggle(e4, 4);
        setupPasswordToggle(e5, 5);

        findViewById(R.id.btn).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                update(view);
            }
        });
    }

    private void setupPasswordToggle(final EditText editText, final int fieldNumber) {
        editText.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                final int DRAWABLE_RIGHT = 2;
                if (event.getAction() == MotionEvent.ACTION_UP) {
                    if (event.getRawX() >= (editText.getRight() - editText.getCompoundDrawables()[DRAWABLE_RIGHT].getBounds().width())) {
                        togglePasswordVisibility(editText, fieldNumber);
                        return true;
                    }
                }
                return false;
            }
        });
    }

    private void togglePasswordVisibility(EditText editText, int fieldNumber) {
        boolean isPasswordVisible;
        if (fieldNumber == 3) {
            isPasswordVisible = isPasswordVisible3 = !isPasswordVisible3;
        } else if (fieldNumber == 4) {
            isPasswordVisible = isPasswordVisible4 = !isPasswordVisible4;
        } else {
            isPasswordVisible = isPasswordVisible5 = !isPasswordVisible5;
        }

        if (isPasswordVisible) {
            editText.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            editText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.baseline_visibility_24, 0);
        } else {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            editText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.baseline_visibility_off_24, 0);
        }

        // Move the cursor to the end of the text
        editText.setSelection(editText.getText().length());
    }

    public void update(View view) {
        if (u != null) {
            String currentPassword = e3.getText().toString();
            String newPassword = e4.getText().toString();
            String confirmPassword = e5.getText().toString();

            // Verify the current password
            if (currentPassword.isEmpty() || !u.getPass().equals(currentPassword)) {
                Toast.makeText(this, "Current password is incorrect", Toast.LENGTH_SHORT).show();
                return;
            }

            // Verify the new password and confirm password match
            if (!newPassword.equals(confirmPassword)) {
                Toast.makeText(this, "New password and confirm password do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // Update user details
            String newUsername = e1.getText().toString();
            String newEmail = e2.getText().toString();

            if (!newUsername.isEmpty()) {
                u.setName(newUsername);
            }

            if (!newEmail.isEmpty()) {
                u.setEmail(newEmail);
            }

            if (!newPassword.isEmpty()) {
                u.setPass(newPassword);
            }

            db.updateUser(u);
            db.saveLoggedInUserId(this, u.getId()); // Update SharedPreferences with the new user ID
            Toast.makeText(this, "User updated successfully", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Failed to update user", Toast.LENGTH_SHORT).show();
        }
    }
}
