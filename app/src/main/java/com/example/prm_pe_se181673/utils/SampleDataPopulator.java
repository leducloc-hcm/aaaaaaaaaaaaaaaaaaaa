package com.example.prm_pe_se181673.utils;

import android.content.Context;

import com.example.prm_pe_se181673.database.ContactDao;
import com.example.prm_pe_se181673.database.ContactGroupDao;
import com.example.prm_pe_se181673.database.DatabaseHelper;
import com.example.prm_pe_se181673.database.GroupChatDao;
import com.example.prm_pe_se181673.models.Contact;
import com.example.prm_pe_se181673.models.GroupChat;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility class to populate sample data for testing
 */
public class SampleDataPopulator {
    
    public static void populateSampleData(Context context) {
        DatabaseHelper dbHelper = DatabaseHelper.getInstance(context);
        ContactDao contactDao = new ContactDao(dbHelper);
        GroupChatDao groupChatDao = new GroupChatDao(dbHelper);
        ContactGroupDao contactGroupDao = new ContactGroupDao(dbHelper);
        
        // Check if data already exists
        if (!contactDao.getAllContacts().isEmpty()) {
            return; // Data already populated
        }
        
        // Create sample contacts
        Contact contact1 = new Contact(null, "John Doe", "+1234567890", "1990-01-15");
        Contact contact2 = new Contact(null, "Jane Smith", "+1234567891", "1992-05-22");
        Contact contact3 = new Contact(null, "Mike Johnson", "+1234567892", "1988-09-10");
        Contact contact4 = new Contact(null, "Emily Davis", "+1234567893", "1995-03-18");
        Contact contact5 = new Contact(null, "David Wilson", "+1234567894", null);
        Contact contact6 = new Contact(null, "Sarah Brown", "+1234567895", "1991-11-25");
        
        contactDao.insert(contact1);
        contactDao.insert(contact2);
        contactDao.insert(contact3);
        contactDao.insert(contact4);
        contactDao.insert(contact5);
        contactDao.insert(contact6);
        
        // Create sample groups
        GroupChat group1 = new GroupChat(null, "Family", null);
        GroupChat group2 = new GroupChat(null, "Work Team", null);
        GroupChat group3 = new GroupChat(null, "Friends", null);
        
        groupChatDao.insert(group1);
        groupChatDao.insert(group2);
        groupChatDao.insert(group3);
        
        // Add contacts to groups
        // Family group: John, Jane, Emily
        List<String> familyMembers = new ArrayList<>();
        familyMembers.add(contact1.getUuid());
        familyMembers.add(contact2.getUuid());
        familyMembers.add(contact4.getUuid());
        contactGroupDao.insertContactsToGroup(group1.getUuid(), familyMembers);
        
        // Work Team group: Mike, David, Sarah
        List<String> workMembers = new ArrayList<>();
        workMembers.add(contact3.getUuid());
        workMembers.add(contact5.getUuid());
        workMembers.add(contact6.getUuid());
        contactGroupDao.insertContactsToGroup(group2.getUuid(), workMembers);
        
        // Friends group: John, Mike, Emily, David
        List<String> friendsMembers = new ArrayList<>();
        friendsMembers.add(contact1.getUuid());
        friendsMembers.add(contact3.getUuid());
        friendsMembers.add(contact4.getUuid());
        friendsMembers.add(contact5.getUuid());
        contactGroupDao.insertContactsToGroup(group3.getUuid(), friendsMembers);
    }
}

