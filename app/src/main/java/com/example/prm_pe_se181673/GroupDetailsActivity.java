package com.example.prm_pe_se181673;

import android.graphics.Color;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Random;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.prm_pe_se181673.adapters.ContactAdapter;
import com.example.prm_pe_se181673.database.ContactDao;
import com.example.prm_pe_se181673.database.DatabaseHelper;
import com.example.prm_pe_se181673.models.Contact;
import com.example.prm_pe_se181673.models.GroupChat;

import java.util.List;

public class GroupDetailsActivity extends AppCompatActivity {
    private TextView textViewGroupAvatar;
    private TextView textViewGroupName;
    private TextView textViewMemberCount;
    private RecyclerView recyclerViewMembers;
    private ContactAdapter contactAdapter;
    
    private ContactDao contactDao;
    private GroupChat groupChat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_group_details);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Initialize database
        DatabaseHelper dbHelper = DatabaseHelper.getInstance(this);
        contactDao = new ContactDao(dbHelper);

        // Get group data from intent
        groupChat = (GroupChat) getIntent().getSerializableExtra("group");
        
        if (groupChat == null) {
            Toast.makeText(this, "Error loading group", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Initialize views
        textViewGroupAvatar = findViewById(R.id.textViewGroupAvatar);
        textViewGroupName = findViewById(R.id.textViewGroupName);
        textViewMemberCount = findViewById(R.id.textViewMemberCount);
        recyclerViewMembers = findViewById(R.id.recyclerViewMembers);

        // Set group name
        textViewGroupName.setText(groupChat.getName());
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(groupChat.getName());
        }
        
        // Set group avatar
        String initial = groupChat.getName() != null && !groupChat.getName().isEmpty() 
                ? groupChat.getName().substring(0, 1).toUpperCase() 
                : "G";
        textViewGroupAvatar.setText(initial);
        textViewGroupAvatar.setBackgroundColor(getColorForGroup(groupChat.getName()));

        // Setup RecyclerView
        recyclerViewMembers.setLayoutManager(new LinearLayoutManager(this));
        contactAdapter = new ContactAdapter(null, contact -> {
            Toast.makeText(this, contact.getName() + "\n" + contact.getPhoneNumber(), 
                    Toast.LENGTH_SHORT).show();
        });
        recyclerViewMembers.setAdapter(contactAdapter);

        // Load members
        loadMembers();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void loadMembers() {
        List<Contact> members = contactDao.getContactsByGroupUuid(groupChat.getUuid());
        contactAdapter.updateContacts(members);
        
        // Update member count
        int count = members.size();
        String memberText = count + (count == 1 ? " member" : " members");
        textViewMemberCount.setText(memberText);
    }
    
    private int getColorForGroup(String name) {
        // Generate consistent color based on name
        int hash = name != null ? name.hashCode() : 0;
        Random random = new Random(hash);
        return Color.rgb(
                50 + random.nextInt(156),
                100 + random.nextInt(156),
                150 + random.nextInt(106)
        );
    }
}

