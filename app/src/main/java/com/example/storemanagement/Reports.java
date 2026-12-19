package com.example.storemanagement;
import android.os.Bundle; import android.widget.TextView; import androidx.appcompat.app.AppCompatActivity;
import com.example.storemanagement.database.DatabaseHelper;
public class Reports extends AppCompatActivity {
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.reports);findViewById(R.id.backButton).setOnClickListener(v->finish());}
 @Override protected void onResume(){super.onResume();DatabaseHelper d=new DatabaseHelper(this);
 ((TextView)findViewById(R.id.productCount)).setText(""+d.getProductCount());
 ((TextView)findViewById(R.id.orderCount)).setText(""+d.getOrderCount());
 ((TextView)findViewById(R.id.revenueCount)).setText(String.format("Rs. %.2f",d.getRevenue()));}
}