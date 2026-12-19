package com.example.storemanagement;
import android.database.Cursor; import android.os.Bundle; import android.widget.TextView; import androidx.appcompat.app.AppCompatActivity;
import com.example.storemanagement.database.DatabaseHelper;
public class Inventory extends AppCompatActivity {
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.inventory);findViewById(R.id.backButton).setOnClickListener(v->finish());}
 @Override protected void onResume(){super.onResume();DatabaseHelper db=new DatabaseHelper(this);Cursor c=db.getProducts();StringBuilder s=new StringBuilder();
 while(c.moveToNext()){int qty=c.getInt(3);s.append(c.getString(1)).append(" (ID ").append(c.getInt(0)).append("): ").append(qty).append(" units");if(qty<=5)s.append("  - LOW STOCK");s.append("\n\n");}c.close();
 ((TextView)findViewById(R.id.inventoryList)).setText(s.length()==0?"No products yet":s.toString());}
}