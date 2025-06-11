package com.example.qrbillgenerator;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.SharedPreferences;
import android.util.Log;

public class Dbhelper extends SQLiteOpenHelper {
    private static final int db_ver = 1;
    private static final String dbname = "user_db";
    private static final String tname = "user";
    private static final String id_col = "id";
    private static final String un_col = "name";
    private static final String em_col = "email";
    private static final String ps_col = "pass";

    public Dbhelper(Context context) {
        super(context, dbname, null, db_ver);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String create = "CREATE TABLE " + tname + " ( "
                + id_col + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + un_col + " TEXT, "
                + em_col + " TEXT, "
                + ps_col + " TEXT" + ");";
        db.execSQL(create);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + tname);
        onCreate(db);
    }

    public long insertUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(un_col, user.getName());
        cv.put(em_col, user.getEmail());
        cv.put(ps_col, user.getPass());
        // Insert user and return the inserted row ID
        return db.insert(tname, null, cv);
    }

    public void updateUser(User u) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(un_col, u.getName());
        cv.put(em_col, u.getEmail());
        cv.put(ps_col, u.getPass());
        String whereClause = id_col + " = ?";
        String[] whereArgs = {String.valueOf(u.getId())};
        int rowsUpdated = db.update(tname, cv, whereClause, whereArgs);
        db.close();

        Log.d("Dbhelper", "Rows updated: " + rowsUpdated);
    }

    public User getUserById(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        User user = null;

        try {
            cursor = db.rawQuery("SELECT * FROM " + tname + " WHERE " + id_col + "=?", new String[]{String.valueOf(userId)});
            if (cursor != null && cursor.moveToFirst()) {
                user = new User();
                user.setId(cursor.getInt(cursor.getColumnIndexOrThrow(id_col)));
                user.setName(cursor.getString(cursor.getColumnIndexOrThrow(un_col)));
                user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(em_col)));
                user.setPass(cursor.getString(cursor.getColumnIndexOrThrow(ps_col)));
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return user;
    }

    public User getUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        User user = null;

        try {
            cursor = db.rawQuery("SELECT * FROM " + tname + " WHERE " + em_col + "=? AND " + ps_col + "=?", new String[]{email, password});
            if (cursor != null && cursor.moveToFirst()) {
                user = new User();
                user.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id"))); // assuming "id" is the primary key column
                user.setName(cursor.getString(cursor.getColumnIndexOrThrow(un_col)));
                user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(em_col)));
                user.setPass(cursor.getString(cursor.getColumnIndexOrThrow(ps_col)));
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return user;
    }

    public void saveLoggedInUserId(Context context, int userId) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("MyAppPreferences", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt("logged_in_user_id", userId);
        editor.apply();
    }

    public int getLoggedInUserId(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("MyAppPreferences", Context.MODE_PRIVATE);
        return sharedPreferences.getInt("logged_in_user_id", -1); // -1 indicates no user ID found
    }

    public String getUsername(Context context) {
        int userId = getLoggedInUserId(context);

        if (userId == -1) {
            return null; // No user ID found, user is not logged in
        }

        SQLiteDatabase db = this.getReadableDatabase();
        String selection = id_col + " = ?";
        String[] selectionArgs = { String.valueOf(userId) };

        Cursor cursor = db.query(tname, new String[]{un_col}, selection, selectionArgs, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            String username = cursor.getString(cursor.getColumnIndexOrThrow(un_col));
            cursor.close();
            return username;
        } else {
            if (cursor != null) {
                cursor.close();
            }
            return null;
        }
    }

    public String getEmail(Context context) {
        int userId = getLoggedInUserId(context);

        if (userId == -1) {
            return null; // No user ID found, user is not logged in
        }

        SQLiteDatabase db = this.getReadableDatabase();
        String selection = id_col + " = ?";
        String[] selectionArgs = { String.valueOf(userId) };

        Cursor cursor = db.query(tname, new String[]{em_col}, selection, selectionArgs, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            String email = cursor.getString(cursor.getColumnIndexOrThrow(em_col));
            cursor.close();
            return email;
        } else {
            if (cursor != null) {
                cursor.close();
            }
            return null;
        }
    }

    public String getPass(Context context) {
        int userId = getLoggedInUserId(context);

        if (userId == -1) {
            return null; // No user ID found, user is not logged in
        }

        SQLiteDatabase db = this.getReadableDatabase();
        String selection = id_col + " = ?";
        String[] selectionArgs = { String.valueOf(userId) };

        Cursor cursor = db.query(tname, new String[]{ps_col}, selection, selectionArgs, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            String pass = cursor.getString(cursor.getColumnIndexOrThrow(ps_col));
            cursor.close();
            return pass;
        } else {
            if (cursor != null) {
                cursor.close();
            }
            return null;
        }
    }
}
