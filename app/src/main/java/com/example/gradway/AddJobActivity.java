package com.example.gradway;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;


public class AddJobActivity extends AppCompatActivity {

    private EditText etCompany, etRole, etLocation, etDeadline;
    private Spinner spStatus;
    private Button btnSave;

    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_job);

        etCompany = findViewById(R.id.etCompany);
        etRole = findViewById(R.id.etRole);
        etLocation = findViewById(R.id.etLocation);
        etDeadline = findViewById(R.id.etDeadline);
        spStatus = findViewById(R.id.spStatus);
        btnSave = findViewById(R.id.btnSaveJob);

        String[] statuses = {"Applied", "Interview", "Offer", "Rejected"};

        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                statuses
        );

        statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatus.setAdapter(statusAdapter);

        db = AppDatabase.getDatabase(this);

        btnSave.setOnClickListener(v -> saveJob());
    }

    private void saveJob() {
        String company = etCompany.getText().toString().trim();
        String role = etRole.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String deadline = etDeadline.getText().toString().trim();
        String status = spStatus.getSelectedItem().toString();

        if (TextUtils.isEmpty(company)) {
            etCompany.setError("Company name is required");
            etCompany.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(role)) {
            etRole.setError("Job role is required");
            etRole.requestFocus();
            return;
        }

        JobApplication job = new JobApplication(
                company,
                role,
                location,
                "",
                deadline,
                status
        );

        db.jobApplicationDao().insert(job);

        Toast.makeText(this, "Application saved", Toast.LENGTH_SHORT).show();
        finish();
    }
}