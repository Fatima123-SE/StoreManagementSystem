package com.example.storemanagement;
import android.content.Intent; import android.os.Bundle; import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity; import com.example.storemanagement.database.DatabaseHelper;
import com.example.storemanagement.utils.SessionManager;
public class Dashboard extends AppCompatActivity {
 DatabaseHelper db;
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.dashboard);db=new DatabaseHelper(this);
 findViewById(R.id.productsButton).setOnClickListener(v->go(Products.class));
 findViewById(R.id.inventoryButton).setOnClickListener(v->go(Inventory.class));
 findViewById(R.id.ordersButton).setOnClickListener(v->go(Orders.class));
 findViewById(R.id.reportsButton).setOnClickListener(v->go(Reports.class));
 findViewById(R.id.logoutButton).setOnClickListener(v->{new SessionManager(this).logout();go(Login.class);finish();});
 }
 @Override protected void onResume(){super.onResume();if(db!=null){
 ((TextView)findViewById(R.id.productCount)).setText(""+db.getProductCount());
 ((TextView)findViewById(R.id.stockCount)).setText(""+db.getTotalStock());
 ((TextView)findViewById(R.id.orderCount)).setText(""+db.getOrderCount());
 ((TextView)findViewById(R.id.revenueCount)).setText(String.format("Rs. %.2f",db.getRevenue()));
 }}
 void go(Class<?> c){startActivity(new Intent(this,c));}
}