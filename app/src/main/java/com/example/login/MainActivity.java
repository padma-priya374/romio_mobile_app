package com.example.login;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;


import android.graphics.Color;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView signupText = findViewById(R.id.signupText);

        String text = "Don't have an account? Sign Up";
        SpannableString spannableString = new SpannableString(text);

        ClickableSpan clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View widget) {
                Toast.makeText(MainActivity.this, "Go to Sign Up page", Toast.LENGTH_SHORT).show();
            }
        };

        spannableString.setSpan(
                clickableSpan,
                text.indexOf("Sign Up"),
                text.length(),
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        spannableString.setSpan(
                new ForegroundColorSpan(Color.parseColor("#004D4D")),
                text.indexOf("Sign Up"),
                text.length(),
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        signupText.setText(spannableString);
        signupText.setMovementMethod(LinkMovementMethod.getInstance());
        signupText.setHighlightColor(Color.TRANSPARENT);
    }
}