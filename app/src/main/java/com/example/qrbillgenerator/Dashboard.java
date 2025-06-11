package com.example.qrbillgenerator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Dashboard extends AppCompatActivity {
    TextView t;
    Dbhelper db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Assuming EdgeToEdge is a custom utility class
        // EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);
        t=findViewById(R.id.tnm);
        db=new Dbhelper(this);
        String username = db.getUsername(this);
        if (username != null) {
            t.setText(username+"..!");
        } else {
            t.setText("No username found");
        }
    }

    public void home(View view) {
        Intent i = new Intent(this, home.class);
        startActivity(i);
    }

    public void profile(View v) {
        Intent i = new Intent(this, Profile.class);
        startActivity(i);
    }
    public void logout(View view){
        Intent i= new Intent(this, MainActivity1.class);
        startActivity(i);
    }
    public void product(View view){
        Intent i= new Intent(this, ProductList.class);
        startActivity(i);
    }
}
