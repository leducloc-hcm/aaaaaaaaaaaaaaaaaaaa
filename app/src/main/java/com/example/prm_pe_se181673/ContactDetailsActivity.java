package com.example.prm_pe_se181673;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.prm_pe_se181673.database.ContactDao;
import com.example.prm_pe_se181673.database.DatabaseHelper;
import com.example.prm_pe_se181673.database.GroupChatDao;
import com.example.prm_pe_se181673.models.Contact;
import com.example.prm_pe_se181673.models.GroupChat;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;
import java.util.Random;

public class ContactDetailsActivity extends AppCompatActivity {
    private TextView textViewAvatar;
    private TextView textViewName;
    private TextView textViewPhone;
    private TextView textViewDob;
    private TextView textViewGroups;
    
    private ContactDao contactDao;
    private GroupChatDao groupChatDao;
    private Contact contact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_details);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.contact_details);
        }

        // Initialize database
        DatabaseHelper dbHelper = DatabaseHelper.getInstance(this);
        contactDao = new ContactDao(dbHelper);
        groupChatDao = new GroupChatDao(dbHelper);

        // Get contact data from intent
        contact = (Contact) getIntent().getSerializableExtra("contact");
        
        if (contact == null) {
            Toast.makeText(this, "Error loading contact", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Initialize views
        textViewAvatar = findViewById(R.id.textViewAvatar);
        textViewName = findViewById(R.id.textViewName);
        textViewPhone = findViewById(R.id.textViewPhone);
        textViewDob = findViewById(R.id.textViewDob);
        textViewGroups = findViewById(R.id.textViewGroups);

        displayContactInfo();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.contact_details_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.action_edit_contact) {
            showEditContactDialog();
            return true;
        } else if (id == R.id.action_delete_contact) {
            showDeleteConfirmationDialog();
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }

    private void displayContactInfo() {
        // Set avatar
        String initial = contact.getName() != null && !contact.getName().isEmpty() 
                ? contact.getName().substring(0, 1).toUpperCase() 
                : "?";
        textViewAvatar.setText(initial);
        textViewAvatar.setBackgroundColor(getColorForContact(contact.getName()));
        
        // Set name
        textViewName.setText(contact.getName());
        
        // Set phone
        textViewPhone.setText(contact.getPhoneNumber());
        
        // Set date of birth
        if (contact.getDateOfBirth() != null && !contact.getDateOfBirth().isEmpty()) {
            textViewDob.setText(contact.getDateOfBirth());
        } else {
            textViewDob.setText("Not set");
            textViewDob.setTextColor(Color.GRAY);
        }
        
        // Set groups
        loadGroups();
    }

    private void loadGroups() {
        List<GroupChat> groups = groupChatDao.getGroupChatsByContactUuid(contact.getUuid());
        
        if (groups.isEmpty()) {
            textViewGroups.setText("Not in any groups");
            textViewGroups.setTextColor(Color.GRAY);
        } else {
            StringBuilder groupNames = new StringBuilder();
            for (int i = 0; i < groups.size(); i++) {
                groupNames.append(groups.get(i).getName());
                if (i < groups.size() - 1) {
                    groupNames.append(", ");
                }
            }
            textViewGroups.setText(groupNames.toString());
            textViewGroups.setTextColor(Color.BLACK);
        }
    }

    private void showEditContactDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.edit_contact);

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_contact, null);
        TextInputEditText editTextName = view.findViewById(R.id.editTextName);
        TextInputEditText editTextPhone = view.findViewById(R.id.editTextPhone);
        TextInputEditText editTextDob = view.findViewById(R.id.editTextDob);

        // Pre-fill with current data
        editTextName.setText(contact.getName());
        editTextPhone.setText(contact.getPhoneNumber());
        if (contact.getDateOfBirth() != null) {
            editTextDob.setText(contact.getDateOfBirth());
        }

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

            // Update contact
            contact.setName(name);
            contact.setPhoneNumber(phone);
            contact.setDateOfBirth(dob != null && !dob.isEmpty() ? dob : null);

            int result = contactDao.update(contact);

            if (result > 0) {
                Toast.makeText(this, R.string.contact_updated_successfully, Toast.LENGTH_SHORT).show();
                displayContactInfo();
            } else {
                Toast.makeText(this, R.string.error_updating_contact, Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton(R.string.cancel, (dialog, which) -> dialog.dismiss());
        builder.create().show();
    }

    private void showDeleteConfirmationDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete_contact)
                .setMessage(R.string.delete_contact_confirmation)
                .setPositiveButton(R.string.delete, (dialog, which) -> {
                    int result = contactDao.delete(contact.getUuid());
                    if (result > 0) {
                        Toast.makeText(this, R.string.contact_deleted_successfully, Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, R.string.error_deleting_contact, Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private int getColorForContact(String name) {
        // Generate consistent color based on name
        int hash = name != null ? name.hashCode() : 0;
        Random random = new Random(hash);
        return Color.rgb(
                100 + random.nextInt(156),
                100 + random.nextInt(156),
                100 + random.nextInt(156)
        );
    }
}

