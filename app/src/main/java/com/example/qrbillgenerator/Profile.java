package com.example.qrbillgenerator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Profile extends AppCompatActivity {

    TextView t1;
    Dbhelper db;
    TextView e,e2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        t1 = findViewById(R.id.t1);
        db = new Dbhelper(this);
        e=findViewById(R.id.e2);
        e2=findViewById(R.id.e3);

        String username = db.getUsername(this);
        if (username != null) {
            t1.setText(username);
        } else {
            t1.setText("No username found");
        }
        String email=db.getEmail(this);
        if(email != null) {
            e.setText(email);
        } else {
            e.setText("No email found");
        }
        String pass=db.getPass(this);
        if(pass != null) {
            e2.setText(pass);
        } else {
            e2.setText("No password found");
        }
    }
    public void edit(View view){
        Intent i= new Intent(this, editProfile.class);
        startActivity(i);

    }
}
