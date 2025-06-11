package com.example.qrbillgenerator;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

public class BillingAdapter extends BaseAdapter {

    private Context context;
    private List<Product> productList;
    private LayoutInflater inflater;

    public BillingAdapter(Context context, List<Product> productList) {
        this.context = context;
        this.productList = productList;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return productList.size();
    }

    @Override
    public Object getItem(int position) {
        return productList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.list_item_billing, parent, false);
        }

        TextView productNameTextView = convertView.findViewById(R.id.productNameTextView);
        TextView productPriceTextView = convertView.findViewById(R.id.productPriceTextView);

        Product product = productList.get(position);

        productNameTextView.setText(product.getName());
        productPriceTextView.setText(String.format("$%.2f", product.getPrice()));

        return convertView;
    }
}
