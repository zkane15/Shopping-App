package com.zeinab.project0;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    String selectedItem = "";
    String selectedPrice = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button shirtBtn = findViewById(R.id.shirtBtn);
        Button shoesBtn = findViewById(R.id.shoesBtn);
        Button bagBtn = findViewById(R.id.bagBtn);
        Button checkoutBtn = findViewById(R.id.checkoutBtn);
        TextView selectedText = findViewById(R.id.selectedText);

        shirtBtn.setOnClickListener(v -> {
            selectedItem = "T-Shirt";
            selectedPrice = "$15.00";
            selectedText.setText("Selected: T-Shirt - $15.00");
        });

        shoesBtn.setOnClickListener(v -> {
            selectedItem = "Shoes";
            selectedPrice = "$40.00";
            selectedText.setText("Selected: Shoes - $40.00");
        });

        bagBtn.setOnClickListener(v -> {
            selectedItem = "Backpack";
            selectedPrice = "$25.00";
            selectedText.setText("Selected: Backpack - $25.00");
        });

        checkoutBtn.setOnClickListener(v -> {
            if (!selectedItem.equals("")) {
                Intent intent = new Intent(MainActivity.this, CheckoutActivity.class);
                intent.putExtra("item", selectedItem);
                intent.putExtra("price", selectedPrice);
                startActivity(intent);
            } else {
                selectedText.setText("Please select an item first.");
            }
        });
    }
}