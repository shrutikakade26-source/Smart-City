package com.example.cpp_projrct;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

public class schools extends AppCompatActivity {
    ImageButton rayat,nirmala,mona,sainik,english,podar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schools);
        rayat = (ImageButton) findViewById(R.id.rayat);
        nirmala = (ImageButton) findViewById(R.id.nirmala);
        mona = (ImageButton) findViewById(R.id.mona);
        sainik = (ImageButton) findViewById(R.id.sainik);
        english = (ImageButton) findViewById(R.id.english);
        podar = (ImageButton) findViewById(R.id.podar);

        rayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(schools.this, schoolrayat.class);
                startActivity(i);
            }
        });
        nirmala.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(schools.this, schoolnirmala.class);
                startActivity(i);
            }
        });
        mona.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(schools.this, schoolmona.class);
                startActivity(i);
            }
        });
        sainik.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(schools.this, schoolsainik.class);
                startActivity(i);
            }
        });
        english.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(schools.this, schoolnewenglish.class);
                startActivity(i);
            }
        });
        podar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(schools.this, schoolpodar.class);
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