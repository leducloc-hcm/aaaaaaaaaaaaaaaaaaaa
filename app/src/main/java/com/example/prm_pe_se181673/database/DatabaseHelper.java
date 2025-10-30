package com.example.prm_pe_se181673.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "ChatGroupManager.db";
    private static final int DATABASE_VERSION = 1;

    // Table names
    public static final String TABLE_CONTACTS = "contacts";
    public static final String TABLE_GROUP_CHATS = "group_chats";
    public static final String TABLE_CONTACT_GROUP_CROSS_REF = "contact_group_cross_ref";

    // Contact table columns
    public static final String COLUMN_CONTACT_UUID = "uuid";
    public static final String COLUMN_CONTACT_NAME = "name";
    public static final String COLUMN_CONTACT_PHONE = "phone_number";
    public static final String COLUMN_CONTACT_DOB = "date_of_birth";

    // GroupChat table columns
    public static final String COLUMN_GROUP_UUID = "uuid";
    public static final String COLUMN_GROUP_NAME = "name";
    public static final String COLUMN_GROUP_AVATAR = "avatar";

    // Cross reference table columns
    public static final String COLUMN_CROSS_CONTACT_UUID = "contact_uuid";
    public static final String COLUMN_CROSS_GROUP_UUID = "group_chat_uuid";

    // Create table statements
    private static final String CREATE_TABLE_CONTACTS = 
        "CREATE TABLE " + TABLE_CONTACTS + " (" +
        COLUMN_CONTACT_UUID + " TEXT PRIMARY KEY, " +
        COLUMN_CONTACT_NAME + " TEXT NOT NULL, " +
        COLUMN_CONTACT_PHONE + " TEXT NOT NULL, " +
        COLUMN_CONTACT_DOB + " TEXT" +
        ")";

    private static final String CREATE_TABLE_GROUP_CHATS = 
        "CREATE TABLE " + TABLE_GROUP_CHATS + " (" +
        COLUMN_GROUP_UUID + " TEXT PRIMARY KEY, " +
        COLUMN_GROUP_NAME + " TEXT NOT NULL, " +
        COLUMN_GROUP_AVATAR + " TEXT" +
        ")";

    private static final String CREATE_TABLE_CONTACT_GROUP_CROSS_REF = 
        "CREATE TABLE " + TABLE_CONTACT_GROUP_CROSS_REF + " (" +
        COLUMN_CROSS_CONTACT_UUID + " TEXT NOT NULL, " +
        COLUMN_CROSS_GROUP_UUID + " TEXT NOT NULL, " +
        "PRIMARY KEY (" + COLUMN_CROSS_CONTACT_UUID + ", " + COLUMN_CROSS_GROUP_UUID + "), " +
        "FOREIGN KEY (" + COLUMN_CROSS_CONTACT_UUID + ") REFERENCES " + TABLE_CONTACTS + "(" + COLUMN_CONTACT_UUID + ") ON DELETE CASCADE, " +
        "FOREIGN KEY (" + COLUMN_CROSS_GROUP_UUID + ") REFERENCES " + TABLE_GROUP_CHATS + "(" + COLUMN_GROUP_UUID + ") ON DELETE CASCADE" +
        ")";

    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    private DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_CONTACTS);
        db.execSQL(CREATE_TABLE_GROUP_CHATS);
        db.execSQL(CREATE_TABLE_CONTACT_GROUP_CROSS_REF);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONTACT_GROUP_CROSS_REF);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_GROUP_CHATS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONTACTS);
        onCreate(db);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }
}

