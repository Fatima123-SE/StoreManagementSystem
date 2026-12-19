
package com.example.storemanagement.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "StoreManagement.db";
    private static final int DATABASE_VERSION = 1;

    // Admin table
    private static final String TABLE_ADMIN = "admin";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // Create database
    @Override
    public void onCreate(SQLiteDatabase db) {

        String createAdminTable =
                "CREATE TABLE admin (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "username TEXT UNIQUE NOT NULL, " +
                        "password TEXT NOT NULL)";

        db.execSQL(createAdminTable);

        // Insert default admin account
        ContentValues values = new ContentValues();
        values.put("username", "admin");
        values.put("password", "admin123");

        db.insert(TABLE_ADMIN, null, values);
    }

    // Upgrade database
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Add migration code when database structure changes.
    }

    // Check login
    public boolean checkLogin(String username, String password) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT id FROM admin WHERE username = ? AND password = ?",
                new String[]{username, password}
        );

        boolean result = cursor.moveToFirst();

        cursor.close();
        db.close();

        return result;
    }

    // Register new admin
    public boolean registerAdmin(String username, String password) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("username", username);
        values.put("password", password);

        long result = db.insert(TABLE_ADMIN, null, values);

        db.close();

        return result != -1;
    }
}