package com.example.project3;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.project3.SecondActivity;

public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_MESSAGE="MESSAGE";
    private EditText editText;
    private TextView textView;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        editText =findViewById(R.id.editText1);
        textView =findViewById(R.id.textmessage1);

        Intent intent =getIntent();
        String message=intent.getStringExtra(SecondActivity.REPLY_MESSAGE);
        textView.setText(message);

    }

    public void openSecondActivity(View view) {
        Intent intent = new Intent(this,SecondActivity.class);
        String message=editText.getText().toString();
        intent.putExtra(EXTRA_MESSAGE,message);
        startActivity(intent);

    }
}