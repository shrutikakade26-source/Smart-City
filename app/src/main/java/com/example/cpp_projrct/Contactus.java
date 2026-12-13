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

public class Contactus extends AppCompatActivity {
    EditText email,msg;
    Button btn;
    DatabaseReference db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contactus);

        msg = (EditText) findViewById(R.id.msg);
        email = (EditText) findViewById(R.id.email);
        btn=(Button) findViewById(R.id.btn);
        db = FirebaseDatabase.getInstance().getReference().child("Contact-Us Data");
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String Message = msg.getText().toString();
                String Email = email.getText().toString();
                String EmailValidation = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
                if (Email.matches(EmailValidation)){
                    if (Message.equals("") || Email.equals(""))
                    {
                        Toast.makeText(Contactus.this, "Enter complete details", Toast.LENGTH_LONG).show();
                    }
                    else
                    {
                        Contactusdata d = new Contactusdata(Message,Email);
                        db.child(Email).setValue(d);
                        Toast.makeText(Contactus.this, "Thank you for contacting us Will catch u soon !", Toast.LENGTH_LONG).show();
                        Intent i9 = new Intent(Contactus.this, homepage.class);
                        startActivity(i9);
                    }
                }
                else
                {
                    Toast.makeText(Contactus.this, "Please Try again later !", Toast.LENGTH_LONG).show();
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