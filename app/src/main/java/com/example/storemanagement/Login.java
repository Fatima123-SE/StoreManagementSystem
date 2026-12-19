
package com.example.storemanagement;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.storemanagement.utils.SessionManager;
import com.example.storemanagement.database.DatabaseHelper;

public class Login extends AppCompatActivity {

 private EditText username, password;
 private Button loginButton;
 private TextView createAccount;

 private SessionManager session;
 private DatabaseHelper database;

 @Override
 protected void onCreate(Bundle savedInstanceState) {
  super.onCreate(savedInstanceState);
  setContentView(R.layout.login);

  username = findViewById(R.id.username);
  password = findViewById(R.id.password);
  loginButton = findViewById(R.id.loginButton);
  createAccount = findViewById(R.id.createAccount);

  session = new SessionManager(this);
  database = new DatabaseHelper(this);

  loginButton.setOnClickListener(v -> {

   String user = username.getText().toString().trim();
   String pass = password.getText().toString();

   if (user.isEmpty() || pass.isEmpty()) {
    Toast.makeText(this,
            "Please enter username and password",
            Toast.LENGTH_SHORT).show();
    return;
   }

   if (database.checkLogin(user, pass)) {

    session.login();

    Toast.makeText(this,
            "Login Successful!",
            Toast.LENGTH_SHORT).show();

    Intent intent = new Intent(Login.this, Dashboard.class);
    startActivity(intent);
    finish();

   } else {
    Toast.makeText(this,
            "Incorrect username or password",
            Toast.LENGTH_SHORT).show();
   }
  });

  createAccount.setOnClickListener(v -> {
   Intent intent = new Intent(Login.this, Register.class);
   startActivity(intent);
  });
 }
}