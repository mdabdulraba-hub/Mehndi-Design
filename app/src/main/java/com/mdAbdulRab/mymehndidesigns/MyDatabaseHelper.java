package com.mdAbdulRab.mymehndidesigns;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class MyDatabaseHelper extends SQLiteOpenHelper {

    // Database Name and Version
    private static final String DATABASE_NAME = "myMehndiDesigns.db";
    private static final int DATABASE_VERSION = 1;

    // Table Name and Columns
    private static final String TABLE_NAME = "loved_items";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_IMAGE_RES = "image_res";

    public MyDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create Table Query
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_IMAGE_RES + " INTEGER)";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Method to insert a loved image into the database
    public void insertLovedImage(int imageRes) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_IMAGE_RES, imageRes);
        db.insert(TABLE_NAME, null, values);
        db.close();
    }

    // Method to retrieve all loved images
    public List<Integer> getAllLovedImages() {
        List<Integer> lovedImages = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String selectQuery = "SELECT * FROM " + TABLE_NAME;
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                lovedImages.add(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IMAGE_RES)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lovedImages;
    }
    public void deleteLovedImage(int imageRes) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, COLUMN_IMAGE_RES + " = ?", new String[]{String.valueOf(imageRes)});
        db.close();
    }
}
