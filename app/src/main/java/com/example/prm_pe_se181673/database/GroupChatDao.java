package com.example.prm_pe_se181673.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.prm_pe_se181673.models.GroupChat;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GroupChatDao {
    private DatabaseHelper dbHelper;

    public GroupChatDao(DatabaseHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    public long insert(GroupChat groupChat) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        if (groupChat.getUuid() == null || groupChat.getUuid().isEmpty()) {
            groupChat.setUuid(UUID.randomUUID().toString());
        }
        
        values.put(DatabaseHelper.COLUMN_GROUP_UUID, groupChat.getUuid());
        values.put(DatabaseHelper.COLUMN_GROUP_NAME, groupChat.getName());
        values.put(DatabaseHelper.COLUMN_GROUP_AVATAR, groupChat.getAvatar());

        long result = db.insert(DatabaseHelper.TABLE_GROUP_CHATS, null, values);
        db.close();
        return result;
    }

    public int update(GroupChat groupChat) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        values.put(DatabaseHelper.COLUMN_GROUP_NAME, groupChat.getName());
        values.put(DatabaseHelper.COLUMN_GROUP_AVATAR, groupChat.getAvatar());

        int result = db.update(DatabaseHelper.TABLE_GROUP_CHATS, values,
                DatabaseHelper.COLUMN_GROUP_UUID + " = ?",
                new String[]{groupChat.getUuid()});
        db.close();
        return result;
    }

    public int delete(String uuid) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete(DatabaseHelper.TABLE_GROUP_CHATS,
                DatabaseHelper.COLUMN_GROUP_UUID + " = ?",
                new String[]{uuid});
        db.close();
        return result;
    }

    public GroupChat getGroupChatByUuid(String uuid) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DatabaseHelper.TABLE_GROUP_CHATS,
                null,
                DatabaseHelper.COLUMN_GROUP_UUID + " = ?",
                new String[]{uuid},
                null, null, null);

        GroupChat groupChat = null;
        if (cursor != null && cursor.moveToFirst()) {
            groupChat = cursorToGroupChat(cursor);
            cursor.close();
        }
        db.close();
        return groupChat;
    }

    public List<GroupChat> getAllGroupChats() {
        List<GroupChat> groupChats = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        Cursor cursor = db.query(DatabaseHelper.TABLE_GROUP_CHATS,
                null, null, null, null, null,
                DatabaseHelper.COLUMN_GROUP_NAME + " ASC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                groupChats.add(cursorToGroupChat(cursor));
            } while (cursor.moveToNext());
            cursor.close();
        }
        db.close();
        return groupChats;
    }

    public List<GroupChat> getGroupChatsByContactUuid(String contactUuid) {
        List<GroupChat> groupChats = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        String query = "SELECT g.* FROM " + DatabaseHelper.TABLE_GROUP_CHATS + " g " +
                "INNER JOIN " + DatabaseHelper.TABLE_CONTACT_GROUP_CROSS_REF + " ref " +
                "ON g." + DatabaseHelper.COLUMN_GROUP_UUID + " = ref." + DatabaseHelper.COLUMN_CROSS_GROUP_UUID + " " +
                "WHERE ref." + DatabaseHelper.COLUMN_CROSS_CONTACT_UUID + " = ? " +
                "ORDER BY g." + DatabaseHelper.COLUMN_GROUP_NAME + " ASC";
        
        Cursor cursor = db.rawQuery(query, new String[]{contactUuid});

        if (cursor != null && cursor.moveToFirst()) {
            do {
                groupChats.add(cursorToGroupChat(cursor));
            } while (cursor.moveToNext());
            cursor.close();
        }
        db.close();
        return groupChats;
    }

    private GroupChat cursorToGroupChat(Cursor cursor) {
        GroupChat groupChat = new GroupChat();
        groupChat.setUuid(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_GROUP_UUID)));
        groupChat.setName(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_GROUP_NAME)));
        
        int avatarIndex = cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_GROUP_AVATAR);
        if (!cursor.isNull(avatarIndex)) {
            groupChat.setAvatar(cursor.getString(avatarIndex));
        }
        
        return groupChat;
    }
}

