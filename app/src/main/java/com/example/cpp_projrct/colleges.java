package com.example.cpp_projrct;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;

public class colleges extends AppCompatActivity {
    ImageButton kbp,arvind,d,yc,dj,i;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_colleges);
        kbp = (ImageButton) findViewById(R.id.kbp);
        arvind = (ImageButton) findViewById(R.id.arvind);
        d = (ImageButton) findViewById(R.id.d);
        yc = (ImageButton) findViewById(R.id.yc);
        dj = (ImageButton) findViewById(R.id.dj);
        i = (ImageButton) findViewById(R.id.i);

        kbp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(colleges.this, collegekbp.class);
                startActivity(i);
            }
        });
        arvind.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(colleges.this,collegearvind.class);
                startActivity(i);
            }
        });
        d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(colleges.this,collegedg.class);
                startActivity(i);
            }
        });
        yc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(colleges.this,collegeycis.class);
                startActivity(i);
            }
        });
        dj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(colleges.this,collegedg.class);
                startActivity(i);
            }
        });
        i.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i=new Intent(colleges.this,collegeismail.class);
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