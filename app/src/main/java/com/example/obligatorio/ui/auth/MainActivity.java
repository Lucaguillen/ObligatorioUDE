package com.example.obligatorio.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.obligatorio.R;
import com.example.obligatorio.ui.home.HomeActivity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

     EditText editCorreo;
     EditText editContrasenia;
     Button registrarButton;
     Button loginButton;

     FirebaseAuth Auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editCorreo = findViewById(R.id.email);
        editContrasenia = findViewById(R.id.password);
        loginButton = findViewById(R.id.login);
        registrarButton = findViewById(R.id.registrar);

        Auth = FirebaseAuth.getInstance();


    }

    public void registrar(View view) {
        String correo = editCorreo.getText().toString();
        String contrasenia = editContrasenia.getText().toString();
        if (TextUtils.isEmpty(correo) || TextUtils.isEmpty(contrasenia)) {
            Toast.makeText(this, "Por favor ingrese su correo y contraseña", Toast.LENGTH_SHORT).show();
        } else {
            Auth.createUserWithEmailAndPassword(correo, contrasenia).addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                @Override
                public void onComplete(@NonNull Task<AuthResult> task) {
                    if (task.isSuccessful()) {
                        Toast.makeText(MainActivity.this, "El usuario se registro con exito", Toast.LENGTH_SHORT).show();
                    } else {
                        Exception e = task.getException();
                        Toast.makeText(MainActivity.this,
                                "Error: " + (e != null ? e.getMessage() : "desconocido"),
                                Toast.LENGTH_LONG).show();
                    }
                }
            });

        }

    }
    public void login(View view) {
        String correo = editCorreo.getText().toString();
        String contrasenia = editContrasenia.getText().toString();
        if (TextUtils.isEmpty(correo) || TextUtils.isEmpty(contrasenia)) {
            Toast.makeText(this, "Por favor ingrese su correo y contraseña", Toast.LENGTH_SHORT).show();
        } else {
            Auth.signInWithEmailAndPassword(correo, contrasenia).addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                @Override
                public void onComplete(@NonNull Task<AuthResult> task) {
                    if (task.isSuccessful()) {
                        Toast.makeText(MainActivity.this, "Bienvenido", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                        startActivity(intent);
                    } else {
                        Exception e = task.getException();
                        Toast.makeText(MainActivity.this,
                                "Error: " + (e != null ? e.getMessage() : "desconocido"),
                                Toast.LENGTH_LONG).show();
                    }
                }
            });

        }
    }
}