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

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Signup extends AppCompatActivity {
Button signup;
EditText name,pass,contact,email;
    DatabaseReference db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);
        name = (EditText) findViewById(R.id.name);
        email = (EditText) findViewById(R.id.email);
        contact = (EditText) findViewById(R.id.contact);
        pass = (EditText) findViewById(R.id.pass);
        signup=(Button) findViewById(R.id.signup);


        db = FirebaseDatabase.getInstance().getReference().child("Signup Data");
        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String Name = name.getText().toString();
                String Password = pass.getText().toString();
                String Contact = contact.getText().toString();
                String Email = email.getText().toString();

                String EmailValidation = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
                if (Email.matches(EmailValidation) && Name.length() >= 2 && Contact.length() == 10)
                {
                    if (Name.equals("") || Email.equals("") || Contact.equals("") ||  Password.equals(""))
                    {
                        Toast.makeText(Signup.this, "Enter complete details", Toast.LENGTH_LONG).show();
                    }
                    else
                    {
                        Signupdata d = new Signupdata(Name, Password,Contact,Email);
                        db.child(Name).setValue(d);
                        Toast.makeText(Signup.this, "Signup Successful", Toast.LENGTH_LONG).show();
                        Intent i9 = new Intent(Signup.this, Login.class);
                        startActivity(i9);
                    }
                }
                else
                {
                    Toast.makeText(Signup.this, "Unsuccessful Signup", Toast.LENGTH_LONG).show();
                }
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