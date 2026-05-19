package com.Andre.SmartMedicalTracker;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class detailActivity extends AppCompatActivity {

    private TextView tvNama, tvAlat, tvNilai, tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Inisialisasi View
        tvNama = findViewById(R.id.tvNama);
        tvAlat = findViewById(R.id.tvAlat);
        tvNilai = findViewById(R.id.tvNilai);
        tvStatus = findViewById(R.id.tvStatus);

        // Mengambil data Parcelable dari Intent
        MedicalRecord record = getIntent().getParcelableExtra("dataMedical");

        if (record != null) {
            tvNama.setText("Nama Pasien : " + record.getPatientName());
            tvAlat.setText("Alat : " + record.getDeviceType());
            tvNilai.setText("Nilai : " + record.getMeasurementValue());
            tvStatus.setText("Status : " + record.getStatus());
        }
    }
}