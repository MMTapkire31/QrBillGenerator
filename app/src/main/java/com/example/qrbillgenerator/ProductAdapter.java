package com.example.qrbillgenerator;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

public class ProductAdapter extends ArrayAdapter<Product> {

    private Context mContext;
    private List<Product> productList;

    public ProductAdapter(Context context, List<Product> list) {
        super(context, 0, list);
        mContext = context;
        productList = list;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View listItem = convertView;
        if (listItem == null) {
            listItem = LayoutInflater.from(mContext).inflate(android.R.layout.simple_list_item_2, parent, false);
        }

        Product currentProduct = productList.get(position);

        TextView name = listItem.findViewById(android.R.id.text1);
        TextView price = listItem.findViewById(android.R.id.text2);

        name.setText(currentProduct.getName());
        price.setText(String.format("$%.2f", currentProduct.getPrice()));

        return listItem;
    }
}