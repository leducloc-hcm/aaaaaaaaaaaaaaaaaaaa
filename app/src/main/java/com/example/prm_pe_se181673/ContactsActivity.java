package com.example.prm_pe_se181673;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.prm_pe_se181673.adapters.ContactAdapter;
import com.example.prm_pe_se181673.database.ContactDao;
import com.example.prm_pe_se181673.database.DatabaseHelper;
import com.example.prm_pe_se181673.models.Contact;
import com.example.prm_pe_se181673.utils.SampleDataPopulator;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;

public class ContactsActivity extends AppCompatActivity {
    private RecyclerView recyclerViewContacts;
    private ContactAdapter contactAdapter;
    private ContactDao contactDao;
    private FloatingActionButton fabAddContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacts);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.contacts);
        }

        // Initialize database
        DatabaseHelper dbHelper = DatabaseHelper.getInstance(this);
        contactDao = new ContactDao(dbHelper);

        // Populate sample data on first run
        SampleDataPopulator.populateSampleData(this);

        // Setup RecyclerView
        recyclerViewContacts = findViewById(R.id.recyclerViewContacts);
        recyclerViewContacts.setLayoutManager(new LinearLayoutManager(this));
        
        contactAdapter = new ContactAdapter(contactDao.getAllContacts(), contact -> {
            // Navigate to ContactDetailsActivity
            Intent intent = new Intent(ContactsActivity.this, ContactDetailsActivity.class);
            intent.putExtra("contact", contact);
            startActivity(intent);
        });
        recyclerViewContacts.setAdapter(contactAdapter);

        // Setup FAB
        fabAddContact = findViewById(R.id.fabAddContact);
        fabAddContact.setOnClickListener(v -> showAddContactDialog());

        // Load contacts
        loadContacts();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.contacts_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        
        if (id == R.id.action_create_group) {
            // Navigate to CreateGroupActivity
            Intent intent = new Intent(ContactsActivity.this, CreateGroupActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.action_view_groups) {
            // Navigate to GroupsActivity
            Intent intent = new Intent(ContactsActivity.this, GroupsActivity.class);
            startActivity(intent);
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadContacts();
    }

    private void loadContacts() {
        List<Contact> contacts = contactDao.getAllContacts();
        contactAdapter.updateContacts(contacts);
    }

    private void showAddContactDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.add_contact);

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_contact, null);
        TextInputEditText editTextName = view.findViewById(R.id.editTextName);
        TextInputEditText editTextPhone = view.findViewById(R.id.editTextPhone);
        TextInputEditText editTextDob = view.findViewById(R.id.editTextDob);

        builder.setView(view);
        builder.setPositiveButton(R.string.save, (dialog, which) -> {
            String name = editTextName.getText() != null ? editTextName.getText().toString().trim() : "";
            String phone = editTextPhone.getText() != null ? editTextPhone.getText().toString().trim() : "";
            String dob = editTextDob.getText() != null ? editTextDob.getText().toString().trim() : null;

            if (name.isEmpty()) {
                Toast.makeText(this, R.string.please_enter_name, Toast.LENGTH_SHORT).show();
                return;
            }

            if (phone.isEmpty()) {
                Toast.makeText(this, R.string.please_enter_phone, Toast.LENGTH_SHORT).show();
                return;
            }

            Contact contact = new Contact(null, name, phone, dob);
            long result = contactDao.insert(contact);

            if (result != -1) {
                Toast.makeText(this, R.string.contact_added_successfully, Toast.LENGTH_SHORT).show();
                loadContacts();
            } else {
                Toast.makeText(this, R.string.error_adding_contact, Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton(R.string.cancel, (dialog, which) -> dialog.dismiss());
        builder.create().show();
    }
}

