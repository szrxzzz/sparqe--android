package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity3 extends AppCompatActivity {

    EditText search_button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        Intent getLoginCredentials=getIntent();
        String loginInput= getLoginCredentials.getStringExtra("username");
        String passwordInput= getLoginCredentials.getStringExtra("password");

        search_button = findViewById(R.id.search_button);
        search_button.setText(loginInput);
    }
}
