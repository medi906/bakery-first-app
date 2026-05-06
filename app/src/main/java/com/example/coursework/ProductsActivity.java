package com.example.coursework;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ProductsActivity extends AppCompatActivity {
    Button btnExit;
    RecyclerView rvProducts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_products);

        btnExit = findViewById(R.id.btnExit);
        rvProducts = findViewById(R.id.rvProducts);

        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
            }
        });

        List<String> productList = new ArrayList<>();
        productList.add("Baguette");
        productList.add("Croissant");
        productList.add("Sourdough Bread");
        productList.add("Brioche");
        productList.add("Ciabatta");
        productList.add("Whole Wheat Bread");
        productList.add("Rye Bread");
        productList.add("Focaccia");

        ProductAdapter adapter = new ProductAdapter(productList);
        rvProducts.setLayoutManager(new LinearLayoutManager(this));
        rvProducts.setAdapter(adapter);
    }
}
