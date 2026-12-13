package com.example.cpp_projrct;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Login extends AppCompatActivity {
    Button login,register;
    EditText name ,pass;
    DatabaseReference db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        name=(EditText) findViewById(R.id.name);
        pass=(EditText) findViewById(R.id.pass);
        login=(Button) findViewById(R.id.login);
        register=(Button) findViewById(R.id.register);
        db = FirebaseDatabase.getInstance().getReference().child("Signup Data");
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String m = name.getText().toString();
                String p = pass.getText().toString();
                db.child(m).get().addOnCompleteListener(new OnCompleteListener<DataSnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<DataSnapshot> task) {
                        String authpass = task.getResult().child("pass").getValue().toString();
                        if (p.equals(authpass)) {
                            Toast.makeText(Login.this, "Login successfully", Toast.LENGTH_LONG).show();
                            Intent i1 = new Intent(Login.this, homepage.class);
                            startActivity(i1);
                        } else {
                            Toast.makeText(Login.this, "Login unsuccessfully", Toast.LENGTH_LONG).show();
                        }
                    }
                });
            }
        });


        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(Login.this, Signup.class);
                startActivity(i);
            }
        });
        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                this.finish();
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
}