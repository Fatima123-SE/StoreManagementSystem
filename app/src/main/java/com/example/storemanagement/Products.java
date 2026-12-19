package com.example.storemanagement;
import android.database.Cursor; import android.os.Bundle; import android.widget.*; import androidx.appcompat.app.AppCompatActivity;
import com.example.storemanagement.database.DatabaseHelper;
public class Products extends AppCompatActivity {
 DatabaseHelper db; EditText name,price,stock,id; TextView list;
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.products);db=new DatabaseHelper(this);
 name=findViewById(R.id.productName);price=findViewById(R.id.productPrice);stock=findViewById(R.id.productStock);id=findViewById(R.id.productId);list=findViewById(R.id.productList);
 findViewById(R.id.saveProductButton).setOnClickListener(v->save());
 findViewById(R.id.deleteProductButton).setOnClickListener(v->delete());
 findViewById(R.id.backButton).setOnClickListener(v->finish()); load();
 }
 void save(){try{String n=name.getText().toString().trim();double p=Double.parseDouble(price.getText().toString());int s=Integer.parseInt(stock.getText().toString());
 if(n.isEmpty()||p<0||s<0)throw new Exception();
 boolean ok;if(id.getText().toString().trim().isEmpty())ok=db.addProduct(n,p,s)>0;
 else ok=db.updateProduct(Integer.parseInt(id.getText().toString()),n,p,s);
 Toast.makeText(this,ok?"Product saved":"Product not found",Toast.LENGTH_SHORT).show();if(ok){clear();load();}
 }catch(Exception e){Toast.makeText(this,"Enter valid name, price and stock",Toast.LENGTH_SHORT).show();}}
 void delete(){try{int productId=Integer.parseInt(id.getText().toString());boolean ok=db.deleteProduct(productId);Toast.makeText(this,ok?"Product deleted":"Product not found",Toast.LENGTH_SHORT).show();if(ok){clear();load();}}catch(Exception e){Toast.makeText(this,"Enter the Product ID to delete",Toast.LENGTH_SHORT).show();}}
 void clear(){name.setText("");price.setText("");stock.setText("");id.setText("");}
 void load(){Cursor c=db.getProducts();StringBuilder s=new StringBuilder();while(c.moveToNext())s.append("ID: ").append(c.getInt(0)).append("\n").append(c.getString(1)).append(" | Rs. ").append(c.getDouble(2)).append(" | Stock: ").append(c.getInt(3)).append("\n\n");c.close();list.setText(s.length()==0?"No products yet":s.toString());}
}