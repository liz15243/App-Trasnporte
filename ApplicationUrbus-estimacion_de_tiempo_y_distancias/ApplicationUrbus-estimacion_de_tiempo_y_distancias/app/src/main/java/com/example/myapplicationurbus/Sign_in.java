package com.example.myapplicationurbus;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.EditText;

public class Sign_in extends AppCompatActivity {

    EditText etNombre, etPassword, etPasswordConfirm, etApellido, etCorreoElectronico;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        etNombre = findViewById(R.id.eTNombre);
        etApellido = findViewById(R.id.eTApellido);
        etPassword = findViewById(R.id.eTPassword);
        etPasswordConfirm = findViewById(R.id.eTPasswordConfirm);
        etCorreoElectronico = findViewById(R.id.eTCorreo);

    }
}