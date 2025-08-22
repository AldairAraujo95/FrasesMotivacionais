package com.frases.frasesmotivacionais;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView frases;
    private Button gerarFrases;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        frases = findViewById(R.id.frases);
        gerarFrases = findViewById(R.id.btnGerarFrases);



        gerarFrases.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String[] frasesMotivacionais = {"Na vida um monte de gente sabe o que fazer, mas poucos fazem, de fato, o que sabem que é preciso.Saber não é o suficiente. Você precisa agir",
                        "Saiba que são suas decisões, e não suas condições, que determinam seu destino\n",
                        "Se você faz o que sempre fez, você obterá o que você sempre obteve\n",
                        "É nos momentos de decisão que o seu destino é traçado\n",
                        "Onde há foco a energia flui\n"};


                Random random = new Random();
                int numerosAleatorios = random.nextInt(frasesMotivacionais.length);
                frases.setText(frasesMotivacionais[numerosAleatorios]);
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }


}
