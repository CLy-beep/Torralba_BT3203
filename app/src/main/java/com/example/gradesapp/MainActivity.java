package com.sheika.ccalcu;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etPrelim, etMidterm, etPrefinal, etFinal;
    Button btnCompute, btnClear;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPrelim = findViewById(R.id.etPrelim);
        etMidterm = findViewById(R.id.etMidterm);
        etPrefinal = findViewById(R.id.etPrefinal);
        etFinal = findViewById(R.id.etFinal);

        btnCompute = findViewById(R.id.btnCompute);
        btnClear = findViewById(R.id.btnClear);
        tvResult = findViewById(R.id.tvResult);

        btnCompute.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    double prelim = Double.parseDouble(etPrelim.getText().toString().trim());
                    double midterm = Double.parseDouble(etMidterm.getText().toString().trim());
                    double prefinal = Double.parseDouble(etPrefinal.getText().toString().trim());
                    double finals = Double.parseDouble(etFinal.getText().toString().trim());

                    double finalGrade =
                            (prelim * 0.20) +
                                    (midterm * 0.20) +
                                    (prefinal * 0.20) +
                                    (finals * 0.40);

                    tvResult.setText("Final Grade: " + String.format("%.2f", finalGrade));

                } catch (Exception e) {
                    Toast.makeText(MainActivity.this,
                            "Please enter all grades correctly",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etPrelim.setText("");
                etMidterm.setText("");
                etPrefinal.setText("");
                etFinal.setText("");
                tvResult.setText("Final Grade:");
            }
        });
    }
}





