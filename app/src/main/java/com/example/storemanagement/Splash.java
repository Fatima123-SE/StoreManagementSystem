package com.example.storemanagement;
import android.content.Intent; import android.os.Bundle; import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity; import com.example.storemanagement.utils.SessionManager;
public class Splash extends AppCompatActivity {
 @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.splash);
 new Handler().postDelayed(()->{Intent i=new Intent(this,new SessionManager(this).isLoggedIn()?Dashboard.class:Login.class);startActivity(i);finish();},900);}
}