package com.example.firstapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.firstapp.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private int counter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        TextView textView = binding.textView;

        // 👉 initial value show করবে
        textView.setText(getString(R.string.counter_text, counter));

        binding.fab.setOnClickListener(v -> {
            counter++;
            textView.setText(getString(R.string.counter_text, counter));
        });
    }
}