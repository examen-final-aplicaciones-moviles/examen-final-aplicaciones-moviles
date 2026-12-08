package com.ispc.florappmovil;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EquipoDesarrolloActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equipo_desarrollo);

        configurarEnlaceGithub(findViewById(R.id.tvGithub1), "https://github.com/CarlosEduardoBalbastro");
        configurarEnlaceGithub(findViewById(R.id.tvGithub2), "https://github.com/NacherBeats");
        configurarEnlaceGithub(findViewById(R.id.tvGithub3), "https://github.com/dariodev18");
        configurarEnlaceGithub(findViewById(R.id.tvGithub4), "https://github.com/kiarafernandez756");
        configurarEnlaceGithub(findViewById(R.id.tvGithub5), "https://github.com/Heredia-Eric");
        configurarEnlaceGithub(findViewById(R.id.tvGithub6), "https://github.com/florlorenzati");

        Button btnVolver = findViewById(R.id.btnVolver);
        btnVolver.setOnClickListener(v -> finish());
    }

    private void configurarEnlaceGithub(TextView textView, String url) {
        textView.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show();
            }
        });
    }
}