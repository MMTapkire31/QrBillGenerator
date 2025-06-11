package com.example.qrbillgenerator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class ProAdapter extends ArrayAdapter<Product> {
    private Context mContext;
    private List<Product> mProductList;

    public ProAdapter(Context context, List<Product> productList) {
        super(context, R.layout.list_item_layout, productList);
        this.mContext = context;
        this.mProductList = productList;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            LayoutInflater inflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            view = inflater.inflate(R.layout.list_item_layout, null);
        }

        // Get product at current position
        Product product = mProductList.get(position);

        // Set product name
        TextView productName = view.findViewById(R.id.textProductName);
        productName.setText(product.getName());

        // Set product price
        TextView productPrice = view.findViewById(R.id.textProductPrice);
        productPrice.setText(String.format("$ %.2f", product.getPrice())); // Format price as currency

        return view;
    }
}

