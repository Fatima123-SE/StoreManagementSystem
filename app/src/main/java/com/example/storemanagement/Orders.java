
package com.example.storemanagement;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.storemanagement.database.DatabaseHelper;

public class Orders extends AppCompatActivity {

 DatabaseHelper db;
 EditText productId, quantity;
 TextView list;
 Button createOrderButton, backButton;

 @Override
 protected void onCreate(Bundle savedInstanceState) {
  super.onCreate(savedInstanceState);

  // Connect Java with add_order.xml
  setContentView(R.layout.add_order);

  db = new DatabaseHelper(this);

  // Connect XML views
  productId = findViewById(R.id.orderProductId);
  quantity = findViewById(R.id.orderQuantity);
  list = findViewById(R.id.ordersList);

  createOrderButton = findViewById(R.id.createOrderButton);
  backButton = findViewById(R.id.backButton);

  // Create order button
  createOrderButton.setOnClickListener(v -> create());

  // Back button
  backButton.setOnClickListener(v -> finish());

  // Display previous orders
  load();
 }

 private void create() {

  String idText = productId.getText().toString().trim();
  String quantityText = quantity.getText().toString().trim();

  if (idText.isEmpty() || quantityText.isEmpty()) {
   Toast.makeText(this,
           "Please enter Product ID and quantity",
           Toast.LENGTH_SHORT).show();
   return;
  }

  try {
   int id = Integer.parseInt(idText);
   int q = Integer.parseInt(quantityText);

   if (id <= 0 || q <= 0) {
    Toast.makeText(this,
            "Enter valid positive numbers",
            Toast.LENGTH_SHORT).show();
    return;
   }

   boolean ok = db.createOrder(id, q);

   if (ok) {
    Toast.makeText(this,
            "Order created successfully! Stock updated.",
            Toast.LENGTH_LONG).show();

    productId.setText("");
    quantity.setText("");

    load();

   } else {
    Toast.makeText(this,
            "Invalid product or insufficient stock",
            Toast.LENGTH_LONG).show();
   }

  } catch (NumberFormatException e) {
   Toast.makeText(this,
           "Please enter valid numbers",
           Toast.LENGTH_SHORT).show();
  }
 }

 private void load() {

  Cursor c = db.getOrders();
  StringBuilder s = new StringBuilder();

  if (c != null) {
   try {
    while (c.moveToNext()) {

     s.append("Order #")
             .append(c.getInt(0))
             .append("\n");

     s.append(c.getString(1))
             .append(" x ")
             .append(c.getInt(2))
             .append(" = Rs. ")
             .append(c.getDouble(3))
             .append("\n");

     s.append(c.getString(4))
             .append("\n\n");
    }
   } finally {
    c.close();
   }
  }

  list.setText(
          s.length() == 0 ? "No orders yet" : s.toString()
  );
 }
}
