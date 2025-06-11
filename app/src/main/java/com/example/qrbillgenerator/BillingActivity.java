package com.example.qrbillgenerator;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import android.widget.Button;


public class BillingActivity extends AppCompatActivity {

    private ListView billingListView;
    private TextView totalBillTextView;
    private List<Product> productList;
    private double totalBill = 0.0;
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "ProductPrefs";
    private static final String PRODUCTS_KEY = "Products";
    private Button btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_billing);

        billingListView = findViewById(R.id.billingListView);
        totalBillTextView = findViewById(R.id.totalBillTextView);
        btnExit= findViewById(R.id.btnExit);

        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        productList = loadProductList();
        BillingAdapter adapter = new BillingAdapter(this, productList);
        billingListView.setAdapter(adapter);

        // Calculate total bill
        updateTotalBill();

        btnExit.setOnClickListener(v -> {
            // Clear product list from SharedPreferences
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.remove(PRODUCTS_KEY);
            editor.apply();

            // Navigate back to shopping process (MainActivity or ListViewActivity)
            Intent intent = new Intent(BillingActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    private List<Product> loadProductList() {
        Gson gson = new Gson();
        String json = sharedPreferences.getString(PRODUCTS_KEY, null);
        if (json != null) {
            return gson.fromJson(json, new TypeToken<List<Product>>() {}.getType());
        }
        return null;
    }

    private void updateTotalBill() {
        totalBill = 0.0;
        if (productList != null) {
            for (Product product : productList) {
                totalBill += product.getPrice();
            }
        }
        totalBillTextView.setText("Total Bill: $" + String.format("%.2f", totalBill));
    }
}
