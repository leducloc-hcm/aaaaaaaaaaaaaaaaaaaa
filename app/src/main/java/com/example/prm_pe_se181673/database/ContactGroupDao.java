package com.example.prm_pe_se181673.database;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

import com.example.prm_pe_se181673.models.ContactGroupCrossRef;

import java.util.List;

public class ContactGroupDao {
    private DatabaseHelper dbHelper;

    public ContactGroupDao(DatabaseHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    public long insert(ContactGroupCrossRef crossRef) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(DatabaseHelper.COLUMN_CROSS_CONTACT_UUID, crossRef.getContactUuid());
        values.put(DatabaseHelper.COLUMN_CROSS_GROUP_UUID, crossRef.getGroupChatUuid());

        long result = db.insert(DatabaseHelper.TABLE_CONTACT_GROUP_CROSS_REF, null, values);
        db.close();
        return result;
    }

    public void insertContactsToGroup(String groupUuid, List<String> contactUuids) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.beginTransaction();
        
        try {
            for (String contactUuid : contactUuids) {
                ContentValues values = new ContentValues();
                values.put(DatabaseHelper.COLUMN_CROSS_CONTACT_UUID, contactUuid);
                values.put(DatabaseHelper.COLUMN_CROSS_GROUP_UUID, groupUuid);
                db.insert(DatabaseHelper.TABLE_CONTACT_GROUP_CROSS_REF, null, values);
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    public int deleteContactFromGroup(String contactUuid, String groupUuid) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete(DatabaseHelper.TABLE_CONTACT_GROUP_CROSS_REF,
                DatabaseHelper.COLUMN_CROSS_CONTACT_UUID + " = ? AND " +
                DatabaseHelper.COLUMN_CROSS_GROUP_UUID + " = ?",
                new String[]{contactUuid, groupUuid});
        db.close();
        return result;
    }

    public int deleteAllContactsFromGroup(String groupUuid) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete(DatabaseHelper.TABLE_CONTACT_GROUP_CROSS_REF,
                DatabaseHelper.COLUMN_CROSS_GROUP_UUID + " = ?",
                new String[]{groupUuid});
        db.close();
        return result;
    }

    public int deleteAllGroupsFromContact(String contactUuid) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete(DatabaseHelper.TABLE_CONTACT_GROUP_CROSS_REF,
                DatabaseHelper.COLUMN_CROSS_CONTACT_UUID + " = ?",
                new String[]{contactUuid});
        db.close();
        return result;
    }
}

