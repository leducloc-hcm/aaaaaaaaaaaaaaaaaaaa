package com.example.prm_pe_se181673.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.prm_pe_se181673.models.Contact;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ContactDao {
    private DatabaseHelper dbHelper;

    public ContactDao(DatabaseHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    public long insert(Contact contact) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        if (contact.getUuid() == null || contact.getUuid().isEmpty()) {
            contact.setUuid(UUID.randomUUID().toString());
        }
        
        values.put(DatabaseHelper.COLUMN_CONTACT_UUID, contact.getUuid());
        values.put(DatabaseHelper.COLUMN_CONTACT_NAME, contact.getName());
        values.put(DatabaseHelper.COLUMN_CONTACT_PHONE, contact.getPhoneNumber());
        values.put(DatabaseHelper.COLUMN_CONTACT_DOB, contact.getDateOfBirth());

        long result = db.insert(DatabaseHelper.TABLE_CONTACTS, null, values);
        db.close();
        return result;
    }

    public int update(Contact contact) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(DatabaseHelper.COLUMN_CONTACT_NAME, contact.getName());
        values.put(DatabaseHelper.COLUMN_CONTACT_PHONE, contact.getPhoneNumber());
        values.put(DatabaseHelper.COLUMN_CONTACT_DOB, contact.getDateOfBirth());

        int result = db.update(DatabaseHelper.TABLE_CONTACTS, values,
                DatabaseHelper.COLUMN_CONTACT_UUID + " = ?",
                new String[]{contact.getUuid()});
        db.close();
        return result;
    }

    public int delete(String uuid) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete(DatabaseHelper.TABLE_CONTACTS,
                DatabaseHelper.COLUMN_CONTACT_UUID + " = ?",
                new String[]{uuid});
        db.close();
        return result;
    }

    public Contact getContactByUuid(String uuid) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DatabaseHelper.TABLE_CONTACTS,
                null,
                DatabaseHelper.COLUMN_CONTACT_UUID + " = ?",
                new String[]{uuid},
                null, null, null);

        Contact contact = null;
        if (cursor != null && cursor.moveToFirst()) {
            contact = cursorToContact(cursor);
            cursor.close();
        }
        db.close();
        return contact;
    }

    public List<Contact> getAllContacts() {
        List<Contact> contacts = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        Cursor cursor = db.query(DatabaseHelper.TABLE_CONTACTS,
                null, null, null, null, null,
                DatabaseHelper.COLUMN_CONTACT_NAME + " ASC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                contacts.add(cursorToContact(cursor));
            } while (cursor.moveToNext());
            cursor.close();
        }
        db.close();
        return contacts;
    }

    public List<Contact> getContactsByGroupUuid(String groupUuid) {
        List<Contact> contacts = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        String query = "SELECT c.* FROM " + DatabaseHelper.TABLE_CONTACTS + " c " +
                "INNER JOIN " + DatabaseHelper.TABLE_CONTACT_GROUP_CROSS_REF + " ref " +
                "ON c." + DatabaseHelper.COLUMN_CONTACT_UUID + " = ref." + DatabaseHelper.COLUMN_CROSS_CONTACT_UUID + " " +
                "WHERE ref." + DatabaseHelper.COLUMN_CROSS_GROUP_UUID + " = ? " +
                "ORDER BY c." + DatabaseHelper.COLUMN_CONTACT_NAME + " ASC";
        
        Cursor cursor = db.rawQuery(query, new String[]{groupUuid});

        if (cursor != null && cursor.moveToFirst()) {
            do {
                contacts.add(cursorToContact(cursor));
            } while (cursor.moveToNext());
            cursor.close();
        }
        db.close();
        return contacts;
    }

    private Contact cursorToContact(Cursor cursor) {
        Contact contact = new Contact();
        contact.setUuid(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_CONTACT_UUID)));
        contact.setName(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_CONTACT_NAME)));
        contact.setPhoneNumber(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_CONTACT_PHONE)));
        
        int dobIndex = cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_CONTACT_DOB);
        if (!cursor.isNull(dobIndex)) {
            contact.setDateOfBirth(cursor.getString(dobIndex));
        }
        
        return contact;
    }
}

