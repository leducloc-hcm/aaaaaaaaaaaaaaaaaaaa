package com.example.prm_pe_se181673;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.prm_pe_se181673.adapters.ContactSelectableAdapter;
import com.example.prm_pe_se181673.database.ContactDao;
import com.example.prm_pe_se181673.database.ContactGroupDao;
import com.example.prm_pe_se181673.database.DatabaseHelper;
import com.example.prm_pe_se181673.database.GroupChatDao;
import com.example.prm_pe_se181673.models.Contact;
import com.example.prm_pe_se181673.models.GroupChat;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class CreateGroupActivity extends AppCompatActivity {
    private TextInputEditText editTextGroupName;
    private RecyclerView recyclerViewSelectContacts;
    private Button btnCreateGroup;
    private ContactSelectableAdapter contactSelectableAdapter;
    
    private ContactDao contactDao;
    private GroupChatDao groupChatDao;
    private ContactGroupDao contactGroupDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_group);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.create_group);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Initialize database
        DatabaseHelper dbHelper = DatabaseHelper.getInstance(this);
        contactDao = new ContactDao(dbHelper);
        groupChatDao = new GroupChatDao(dbHelper);
        contactGroupDao = new ContactGroupDao(dbHelper);

        // Initialize views
        editTextGroupName = findViewById(R.id.editTextGroupName);
        recyclerViewSelectContacts = findViewById(R.id.recyclerViewSelectContacts);
        btnCreateGroup = findViewById(R.id.btnCreateGroup);

        // Setup RecyclerView
        recyclerViewSelectContacts.setLayoutManager(new LinearLayoutManager(this));
        List<Contact> contacts = contactDao.getAllContacts();
        contactSelectableAdapter = new ContactSelectableAdapter(contacts);
        recyclerViewSelectContacts.setAdapter(contactSelectableAdapter);

        // Setup create button
        btnCreateGroup.setOnClickListener(v -> createGroup());
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void createGroup() {
        String groupName = editTextGroupName.getText() != null 
                ? editTextGroupName.getText().toString().trim() 
                : "";

        if (groupName.isEmpty()) {
            Toast.makeText(this, R.string.please_enter_group_name, Toast.LENGTH_SHORT).show();
            return;
        }

        List<Contact> selectedContacts = contactSelectableAdapter.getSelectedContacts();
        if (selectedContacts.isEmpty()) {
            Toast.makeText(this, R.string.please_select_contacts, Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            // Create group
            GroupChat groupChat = new GroupChat(null, groupName, null);
            long result = groupChatDao.insert(groupChat);

            if (result != -1) {
                // Add selected contacts to the group
                List<String> contactUuids = new ArrayList<>();
                for (Contact contact : selectedContacts) {
                    contactUuids.add(contact.getUuid());
                }
                
                contactGroupDao.insertContactsToGroup(groupChat.getUuid(), contactUuids);

                Toast.makeText(this, R.string.group_created_successfully, Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, R.string.error_creating_group, Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, R.string.error_creating_group + ": " + e.getMessage(), 
                    Toast.LENGTH_SHORT).show();
        }
    }
}

