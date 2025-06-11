package com.example.qrbillgenerator;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class ListViewActivity extends AppCompatActivity {

    private ListView listView;
    private TextView totalBillTextView;
    private Button btnAdd, btnCancel, btnFinalBill;
    private List<Product> productList;
    private ProductAdapter adapter;
    private double totalBill = 0.0;
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "ProductPrefs";
    private static final String PRODUCTS_KEY = "Products";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_view);

        listView = findViewById(R.id.listView);
        totalBillTextView = findViewById(R.id.totalBillTextView);
        btnAdd = findViewById(R.id.btnAdd);
        btnCancel = findViewById(R.id.btnCancel);
        btnFinalBill = findViewById(R.id.btnFinalBill);

        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        productList = loadProductList();
        adapter = new ProductAdapter(this, productList);
        listView.setAdapter(adapter);

        // Update total bill
        updateTotalBill();

        // Check if there is scanned data received from ScanActivity
        if (getIntent().hasExtra("scannedData")) {
            String scannedData = getIntent().getStringExtra("scannedData");
            Log.d("ListViewActivity", "Received scanned data: " + scannedData);

            // Process the scanned data to add a product to the list
            if (isValidScannedData(scannedData)) {
                Product product = createProductFromScannedData(scannedData);
                if (product != null) {
                    productList.add(product);
                    saveProductList(productList);
                    adapter.notifyDataSetChanged();

                    totalBill += product.getPrice();
                    totalBillTextView.setText("Total Bill: $" + String.format("%.2f", totalBill));
                } else {
                    Log.e("ListViewActivity", "Error creating product from scanned data");
                }
            } else {
                Log.e("ListViewActivity", "Invalid scanned data format");
            }
        } else {
            Log.e("ListViewActivity", "No scanned data received");
        }

        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(ListViewActivity.this, ScanActivity.class);
            startActivity(intent);
        });

        btnCancel.setOnClickListener(v -> {
            if (!productList.isEmpty()) {
                Product lastProduct = productList.remove(productList.size() - 1);
                saveProductList(productList);
                totalBill -= lastProduct.getPrice();
                totalBillTextView.setText("Total Bill: $" + String.format("%.2f", totalBill));
                adapter.notifyDataSetChanged();
            } else {
                Log.e("ListViewActivity", "No product to cancel");
            }
        });

        btnFinalBill.setOnClickListener(v -> {
            Intent intent = new Intent(ListViewActivity.this, BillingActivity.class);
            startActivity(intent);
        });
    }

    private boolean isValidScannedData(String scannedData) {
        return scannedData != null && scannedData.contains(",") && scannedData.contains(":");
    }

    private Product createProductFromScannedData(String scannedData) {
        try {
            String[] parts = scannedData.split(",");
            if (parts.length == 2) {
                String namePart = parts[0];
                String pricePart = parts[1];

                if (namePart.contains(":") && pricePart.contains(":")) {
                    String name = namePart.split(":")[1].trim();
                    double price = Double.parseDouble(pricePart.split(":")[1].trim());

                    Log.d("ListViewActivity", "Parsed name: " + name);
                    Log.d("ListViewActivity", "Parsed price: " + price);

                    return new Product(name, price);
                } else {
                    Log.e("ListViewActivity", "Scanned data format is incorrect");
                }
            } else {
                Log.e("ListViewActivity", "Scanned data format is incorrect");
            }
        } catch (Exception e) {
            Log.e("ListViewActivity", "Error parsing scanned data", e);
        }
        return null;
    }

    private void saveProductList(List<Product> productList) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Gson gson = new Gson();
        String json = gson.toJson(productList);
        editor.putString(PRODUCTS_KEY, json);
        editor.apply();
    }

    private List<Product> loadProductList() {
        Gson gson = new Gson();
        String json = sharedPreferences.getString(PRODUCTS_KEY, null);
        if (json != null) {
            return gson.fromJson(json, new TypeToken<List<Product>>() {}.getType());
        }
        return new ArrayList<>();
    }

    private void updateTotalBill() {
        totalBill = 0.0;
        for (Product product : productList) {
            totalBill += product.getPrice();
        }
        totalBillTextView.setText("Total Bill: $" + String.format("%.2f", totalBill));
    }
}
