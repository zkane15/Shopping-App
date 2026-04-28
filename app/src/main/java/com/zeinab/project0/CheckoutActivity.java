package com.zeinab.project0;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CheckoutActivity extends AppCompatActivity {

    EditText nameInput;
    EditText cardInput;
    EditText expInput;
    EditText cvvInput;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        TextView itemText = findViewById(R.id.itemText);
        nameInput = findViewById(R.id.nameInput);
        cardInput = findViewById(R.id.cardInput);
        expInput = findViewById(R.id.expInput);
        cvvInput = findViewById(R.id.cvvInput);
        Button buyBtn = findViewById(R.id.buyBtn);
        resultText = findViewById(R.id.resultText);

        String item = getIntent().getStringExtra("item");
        String price = getIntent().getStringExtra("price");

        itemText.setText("Buying: " + item + " - " + price);

        buyBtn.setOnClickListener(v -> checkInfo());
    }

    private void checkInfo() {
        String name = nameInput.getText().toString();
        String card = cardInput.getText().toString();
        String exp = expInput.getText().toString();
        String cvv = cvvInput.getText().toString();

        if (name.equals("")) {
            resultText.setText("Enter the name on the card.");
        } else if (card.length() != 16) {
            resultText.setText("Card number should be 16 numbers.");
        } else if (exp.length() != 5 || !exp.contains("/")) {
            resultText.setText("Expiration should look like MM/YY.");
        } else if (cvv.length() != 3) {
            resultText.setText("CVV should be 3 numbers.");
        } else {
            resultText.setText("Purchase complete!");
        }
    }
}