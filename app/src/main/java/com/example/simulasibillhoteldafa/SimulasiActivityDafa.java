package com.example.simulasibillhoteldafa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class SimulasiActivityDafa extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_simulasi_dafa);

        EditText edtNama = findViewById(R.id.edtNama);
        EditText edtLama = findViewById(R.id.edtLama);
        EditText edtBiayaLain = findViewById(R.id.edtBiayaLain);
        Spinner spTipe = findViewById(R.id.spTipe);
        Button btnHitung = findViewById(R.id.btnHitung);

        String[] kamar = {
                "Standard Room",
                "Deluxe Room",
                "Suite Room"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                kamar
        );
        spTipe.setAdapter(adapter);

        btnHitung.setOnClickListener(v -> {
            Intent i = new Intent(SimulasiActivityDafa.this, HasilActivityDafa.class);
            i.putExtra("nama", edtNama.getText().toString());
            i.putExtra("lama", Integer.parseInt(edtLama.getText().toString()));
            i.putExtra("tipe", spTipe.getSelectedItem().toString());
            i.putExtra("lain", Integer.parseInt(edtBiayaLain.getText().toString()));
            startActivity(i);
        });
    }
}
