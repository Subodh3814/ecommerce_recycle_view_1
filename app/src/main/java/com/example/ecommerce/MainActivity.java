package com.example.ecommerce;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<Product> products;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        products = new ArrayList<>();

        products.add(new Product(R.drawable.phone,
                "Samsung Phone",
                "Latest Samsung smartphone",
                24999));

        products.add(new Product(R.drawable.headphone,
                "Boat Airdopes",
                "Wireless earbuds",
                1499));

        products.add(new Product(R.drawable.watch,
                "Smart Watch",
                "Fitness smartwatch",
                2999));

        ProductAdapter adapter =
                new ProductAdapter(this, products);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if(item.getItemId()==R.id.menuCart){
            startActivity(new Intent(
                    MainActivity.this,
                    CartActivity.class));
        }

        return true;
    }
}