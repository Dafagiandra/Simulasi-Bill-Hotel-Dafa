package com.example.simulasibillhoteldafa;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HasilActivityDafa extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil_dafa);

        TextView tvHasil = findViewById(R.id.tvHasil);
        Button btnKembali = findViewById(R.id.btnKembali);

        String nama = getIntent().getStringExtra("nama");
        int lama = getIntent().getIntExtra("lama", 0);
        String tipe = getIntent().getStringExtra("tipe");
        int biayaLain = getIntent().getIntExtra("lain", 0);

        int tarif = 0;
        if (tipe.equals("Standard Room")) {
            tarif = 250000;
        } else if (tipe.equals("Deluxe Room")) {
            tarif = 350000;
        } else if (tipe.equals("Suite Room")) {
            tarif = 450000;
        }

        int biayaKotor = tarif * lama;
        int diskon = biayaKotor > 750000 ? biayaKotor * 10 / 100 : 0;
        int pajak = biayaKotor * 10 / 100;
        int biayaBersih = (biayaKotor - diskon) + pajak + biayaLain;

        tvHasil.setText(
                "Nama Tamu : " + nama +
                        "\nLama Inap : " + lama + " malam" +
                        "\nTipe Kamar : " + tipe +
                        "\nBiaya Lainnya : " + biayaLain +
                        "\n\nBiaya Kotor : " + biayaKotor +
                        "\nDiskon : " + diskon +
                        "\nPajak : " + pajak +
                        "\n\nBiaya Bersih : " + biayaBersih
        );

        btnKembali.setOnClickListener(v -> finish());
    }
}
