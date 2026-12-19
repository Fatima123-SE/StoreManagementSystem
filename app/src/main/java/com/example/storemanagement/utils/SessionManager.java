package com.example.storemanagement.utils;
import android.content.Context;
import android.content.SharedPreferences;
public class SessionManager {
    private final SharedPreferences p;
    public SessionManager(Context c){p=c.getSharedPreferences("admin_session",Context.MODE_PRIVATE);}
    public void login(){p.edit().putBoolean("logged_in",true).apply();}
    public void logout(){p.edit().clear().apply();}
    public boolean isLoggedIn(){return p.getBoolean("logged_in",false);}
}