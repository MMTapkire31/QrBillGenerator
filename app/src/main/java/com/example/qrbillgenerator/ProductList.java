package com.example.qrbillgenerator;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;



public class ProductList extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pro_list);

        // Create list of products
        List<Product> products = new ArrayList<>();
        products.add(new Product("Maggi", 19.99));
        products.add(new Product("Bread", 19.99));
        products.add(new Product("Milk", 32.99));
        products.add(new Product("Parle Biscuits", 19.99));
        products.add(new Product("Stainless Steel Water Bottle", 149.00));
        products.add(new Product("Kitkat", 19.99));
        products.add(new Product("Shree Plain Kaju 200 g", 239.00));
        products.add(new Product("Ossum Blossom, Perfume", 265.00));
        products.add(new Product("Colgate Toothpaste 200 g", 125.00));
        products.add(new Product("Maaza Mango Drink", 59.00));
        products.add(new Product("Bluetooth Wireless Headphone", 626.00));
        products.add(new Product("Bournvita 1 kg", 352.00));
        products.add(new Product("Sunfeast Dark Fantasy Original Choco", 97.00));
        products.add(new Product("Kaju Katli 400g", 309.00));
        products.add(new Product("Classmate Notebooks(Pack of 6)", 415.56));
        products.add(new Product("Flower Pot Hand Painted", 199.00));
        products.add(new Product("StrapLt Laptop Sleeve/Cover", 269.00));
        products.add(new Product("Wireless Optical Mouse", 323.00));
        products.add(new Product("fluorescent Highlighter (Set of 5, Multicolor)", 133.00));
        products.add(new Product("College Bag", 267.00));

        // Set up ListView
        ListView listView = findViewById(R.id.listView);
        ProAdapter adapter = new ProAdapter(this, products);
        listView.setAdapter(adapter);
    }
}
