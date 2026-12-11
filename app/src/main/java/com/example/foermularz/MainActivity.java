package com.example.foermularz;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    public  EditText imie;
    public  EditText nazwisko;
    public  EditText email;
    public EditText haslo;
    public Button rejka;
    public TextView status;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imie = findViewById(R.id.imie);
        nazwisko = findViewById(R.id.nazwisko);
        email = findViewById(R.id.email);
        haslo = findViewById(R.id.haslo);
        rejka = findViewById(R.id.rejka);
        status = findViewById(R.id.status);

        rejka.setOnClickListener(v->wyslanie());


    }
    public void wyslanie(){
        String imie1 = imie.getText().toString().trim();
        String nazwisko1 = nazwisko.getText().toString().trim();
        String email1 = email.getText().toString().trim();
        String haslo1 = haslo.getText().toString().trim();

        if (imie1.isEmpty()||nazwisko1.isEmpty()||email1.isEmpty()||haslo1.isEmpty()){
            blad("wypelnij pola");
            return;

        }
        if(!email1.contains("@")|| !email1.contains(".")){
            blad("wpisz dobry email");
            return;
        }
        List<String> cosik = new ArrayList<>();
        if (haslo1.length()<8){
            cosik.add("haslo musi miec 8 znakow");
        }
        boolean dl = false;
        boolean ml = false;
        boolean zs = false;
        for(int i=0; i <haslo1.length();i++){
            char c = haslo1.charAt(i);
            if(Character.isUpperCase(c)){
                dl = true;
            }else if (Character.isLowerCase(c)){
                ml=true;
            }else if(!Character.isDigit(c)){
                zs = true;
            }
        }
        if (!dl){
            cosik.add("duza litere");

        }
        if (!zs){
            cosik.add("znak specjalny");

        }
        if (!ml){
            cosik.add("mala litere");

        }
        if (!cosik.isEmpty()){
            String waider="haslo musi miec: "+String.join(",",cosik);
            blad(waider);
            return;
        }
        status.setTextColor(Color.parseColor("#2E7D32"));
        status.setText("Dane są poprawne");
        Toast.makeText(this ,"Dane są poprawne",Toast.LENGTH_SHORT).show();

    }
    public void blad(String wiad){
        status.setTextColor(Color.parseColor("#C62828"));
        status.setText(wiad);
        Toast.makeText(this,wiad,Toast.LENGTH_SHORT).show();
    }

}