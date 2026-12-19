package com.example.storemanagement;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.storemanagement.database.DatabaseHelper;

public class AddOrder extends AppCompatActivity {
    DatabaseHelper db;
    EditText productId, quantity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_order);
        db = new DatabaseHelper(this);

        productId = findViewById(R.id.orderProductId);
        quantity = findViewById(R.id.orderQuantity);

        findViewById(R.id.createOrderButton).setOnClickListener(v -> create());
        findViewById(R.id.backButton).setOnClickListener(v -> finish());
    }

    void create() {
        try {
            int id = Integer.parseInt(productId.getText().toString());
            int q = Integer.parseInt(quantity.getText().toString());
            boolean ok = db.createOrder(id, q);
            Toast.makeText(this, ok ? "Order created; stock updated" : "Invalid product, quantity or insufficient stock", Toast.LENGTH_LONG).show();
            if (ok) {
                productId.setText("");
                quantity.setText("");
                finish();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid Product ID and quantity", Toast.LENGTH_SHORT).show();
        }
    }
}
