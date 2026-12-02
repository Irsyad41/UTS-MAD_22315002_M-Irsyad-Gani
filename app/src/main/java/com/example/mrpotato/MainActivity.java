package com.example.mrpotato;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ImageView tangan,telinga,mata,alis,kacamata,topi,mulut,kumis,hidung,sepatu;
    CheckBox boxtangan,boxtelinga,boxmata,boxalis,boxkacamata,boxtopi,boxmulut,boxkumis,boxhidung,boxsepatu;

    @SuppressLint("MissingInflatedId")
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

        tangan = findViewById(R.id.tangan);
        telinga = findViewById(R.id.telinga);
        mata = findViewById(R.id.mata);
        alis = findViewById(R.id.alis);
        kacamata = findViewById(R.id.kacamata);
        topi = findViewById(R.id.topi);
        mulut = findViewById(R.id.mulut);
        kumis = findViewById(R.id.kumis);
        hidung = findViewById(R.id.hidung);
        sepatu = findViewById(R.id.sepatu);

        boxtangan = findViewById(R.id.boxtangan);
        boxtelinga = findViewById(R.id.boxtelinga);
        boxmata = findViewById(R.id.boxmata);
        boxalis = findViewById(R.id.boxalis);
        boxkacamata = findViewById(R.id.boxkacamata);
        boxtopi = findViewById(R.id.boxtopi);
        boxmulut = findViewById(R.id.boxmulut);
        boxkumis = findViewById(R.id.boxkumis);
        boxhidung = findViewById(R.id.boxhidung);
        boxsepatu = findViewById(R.id.boxsepatu);

        tangan.setVisibility(View.GONE);
        telinga.setVisibility(View.INVISIBLE);
        mata.setVisibility(View.INVISIBLE);
        alis.setVisibility(View.INVISIBLE);
        kacamata.setVisibility(View.INVISIBLE);
        topi.setVisibility(View.INVISIBLE);
        mulut.setVisibility(View.INVISIBLE);
        kumis.setVisibility(View.INVISIBLE);
        hidung.setVisibility(View.INVISIBLE);
        sepatu.setVisibility(View.INVISIBLE);


        boxtangan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (boxtangan.isChecked()) {
                    tangan.setVisibility(View.VISIBLE);
                } else {
                    tangan.setVisibility(View.INVISIBLE);
                }
            }
        });
        boxtelinga.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (boxtelinga.isChecked()) {
                    telinga.setVisibility(View.VISIBLE);
                } else {
                    telinga.setVisibility(View.INVISIBLE);
                }
            }
        });
        boxmata.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (boxmata.isChecked()) {
                    mata.setVisibility(View.VISIBLE);
                } else {
                    mata.setVisibility(View.INVISIBLE);
                }
            }
        });
        boxalis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (boxalis.isChecked()) {
                    alis.setVisibility(View.VISIBLE);
                } else {
                    alis.setVisibility(View.INVISIBLE);
                }
            }
        });
        boxkacamata.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (boxkacamata.isChecked()) {
                    kacamata.setVisibility(View.VISIBLE);
                } else {
                    kacamata.setVisibility(View.INVISIBLE);
                }
            }
        });
        boxtopi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (boxtopi.isChecked()) {
                    topi.setVisibility(View.VISIBLE);
                } else {
                    topi.setVisibility(View.INVISIBLE);
                }
            }
        });
        boxmulut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (boxmulut.isChecked()) {
                    mulut.setVisibility(View.VISIBLE);
                } else {
                    mulut.setVisibility(View.INVISIBLE);
                }
            }
        });
        boxkumis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (boxkumis.isChecked()) {
                    kumis.setVisibility(View.VISIBLE);
                } else {
                    kumis.setVisibility(View.INVISIBLE);
                }
            }
        });
        boxhidung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (boxhidung.isChecked()) {
                    hidung.setVisibility(View.VISIBLE);
                } else {
                    hidung.setVisibility(View.INVISIBLE);
                }
            }
        });
        boxsepatu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (boxsepatu.isChecked()) {
                    sepatu.setVisibility(View.VISIBLE);
                } else {
                    sepatu.setVisibility(View.INVISIBLE);
                }
            }
        });
    }
}