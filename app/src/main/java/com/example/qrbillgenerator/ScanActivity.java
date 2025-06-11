package com.example.qrbillgenerator;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;

public class ScanActivity extends AppCompatActivity {

    private Button btnScan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qrscan);

        btnScan = findViewById(R.id.b1);
        btnScan.setOnClickListener(v -> startQRScanner());
    }

    private void startQRScanner() {
        IntentIntegrator integrator = new IntentIntegrator(this);
        integrator.setOrientationLocked(false);  // Allow rotation
        integrator.setPrompt("Scan a QR Code");
        integrator.initiateScan();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Log.d("ScanActivity", "onActivityResult: requestCode=" + requestCode + ", resultCode=" + resultCode);

        if (requestCode == 49374) {
            IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
            if (result != null) {
                String scannedData = result.getContents();
                Log.d("ScanActivity", "Scanned data: " + scannedData);

                if (scannedData != null && !scannedData.isEmpty()) {
                    String[] productInfo = scannedData.split(":");
                    if (productInfo.length == 2) {
                        String productName = productInfo[0];
                        String productPrice = productInfo[1];

                        String formattedData = "name:" + productName + ",price:" + productPrice;
                        Intent intent = new Intent(this, ListViewActivity.class);
                        intent.putExtra("scannedData", formattedData);
                        startActivity(intent);
                        Log.d("ScanActivity", "Starting ListViewActivity with scannedData=" + formattedData);
                    } else {
                        Log.e("ScanActivity", "Scanned data format error");
                    }
                } else {
                    Log.e("ScanActivity", "Scanned data is null or empty");
                }
            } else {
                Log.e("ScanActivity", "Scan result not OK");
            }
        } else {
            Log.e("ScanActivity", "Unexpected request code");
        }
    }
}