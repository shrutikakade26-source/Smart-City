package com.example.cpp_projrct;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

public class SOS_Help extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sos_help);



        LinearLayout halfContainer = findViewById(R.id.a);
        LinearLayout remainingContainer = findViewById(R.id.b);

        // Example: Adding fragments to the containers
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

        // Replace these lines with your own fragments
        fragmentTransaction.replace(halfContainer.getId(), new FirstFragment());
        fragmentTransaction.replace(remainingContainer.getId(), new SecondFragment());

        fragmentTransaction.commit();

    }
}