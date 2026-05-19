package com.Andre.SmartMedicalTracker;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etNama, etNilai;
    private RadioGroup radioGroup;
    private Button btnProses;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi View
        etNama = findViewById(R.id.etNama);
        etNilai = findViewById(R.id.etNilai);
        radioGroup = findViewById(R.id.radioGroup);
        btnProses = findViewById(R.id.btnProses);

        btnProses.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String nilaiText = etNilai.getText().toString().trim();
            int selectedId = radioGroup.getCheckedRadioButtonId();

            // Validasi Input Kosong
            if (nama.isEmpty() || nilaiText.isEmpty() || selectedId == -1) {
                Toast.makeText(MainActivity.this, "Input tidak boleh kosong", Toast.LENGTH_SHORT).show();
                return;
            }

            double nilai = Double.parseDouble(nilaiText);
            RadioButton selectedRadio = findViewById(selectedId);
            String alat = selectedRadio.getText().toString();

            // Logika Penentuan Status
            String status = "Normal";
            if (alat.equals("Termometer Digital") && nilai > 37.5) {
                status = "Anomali";
            } else if (alat.equals("Oksimeter") && nilai < 95) {
                status = "Anomali";
            } else if (alat.equals("Tensimeter") && nilai > 130) {
                status = "Anomali";
            }

            // Membuat Object MedicalRecord (Parcelable)
            MedicalRecord record = new MedicalRecord(nama, alat, nilai, status);

            // Logcat untuk Debugging
            Log.d("DEBUGA_MEDICAL_APP", record.toString());

            // Kirim Data ke detailActivity
            Intent intent = new Intent(MainActivity.this, detailActivity.class);
            intent.putExtra("dataMedical", record);
            startActivity(intent);
        });
    }
}