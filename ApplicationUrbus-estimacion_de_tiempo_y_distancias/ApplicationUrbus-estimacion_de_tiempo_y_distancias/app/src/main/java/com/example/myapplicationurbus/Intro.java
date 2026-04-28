package com.example.myapplicationurbus;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputEditText;

public class Intro extends AppCompatActivity {
    private EditText etUsuario,etContraseña;
    private Button bAcceder,bRegistrarse;
    private TextInputEditText cositas;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro);

        etContraseña=findViewById(R.id.editTextTextPassword);
        etUsuario=findViewById(R.id.editTextTextPersonName);
        bAcceder=findViewById(R.id.button3);
        bRegistrarse=findViewById(R.id.button4);

        bAcceder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = etUsuario.getText().toString().trim();
                String password = etContraseña.getText().toString().trim();
                if (email.equals("") && password.equals("")){
                    Toast.makeText(getApplicationContext(),"favor de ingresar datos al campo ",Toast.LENGTH_LONG).show();
                }else{
                    if (email.equals("n") && password.equals("1")){ //comprara BD
                       Intent login =new Intent(getApplicationContext(),MainActivity.class);
                       startActivity(login);
                        finish();
                    }else{
                        Toast.makeText(getApplicationContext(),"Datos incorrectos. Favor de verificar datos",Toast.LENGTH_LONG).show();
                    }
                }
            }
        });

        bRegistrarse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent sign_in =new Intent(getApplicationContext(), Sign_in.class);
                startActivity(sign_in);
            }
        });
    }
}