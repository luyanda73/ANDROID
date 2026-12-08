package com.lulu.registrationform;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText name, email, password, contactName, message;
    Button register, send;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        contactName = findViewById(R.id.contactName);
        message = findViewById(R.id.message);

        register = findViewById(R.id.register);
        send = findViewById(R.id.send);

        register.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Registration Successful!",
                    Toast.LENGTH_SHORT).show();
        });

        send.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Message Sent!",
                    Toast.LENGTH_SHORT).show();
        });
    }
}