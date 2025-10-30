package com.example.prm_pe_se181673;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.prm_pe_se181673.adapters.GroupAdapter;
import com.example.prm_pe_se181673.database.ContactDao;
import com.example.prm_pe_se181673.database.DatabaseHelper;
import com.example.prm_pe_se181673.database.GroupChatDao;
import com.example.prm_pe_se181673.models.GroupChat;

import java.util.List;

public class GroupsActivity extends AppCompatActivity {
    private RecyclerView recyclerViewGroups;
    private GroupAdapter groupAdapter;
    private GroupChatDao groupChatDao;
    private ContactDao contactDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_groups);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.view_groups);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Initialize database
        DatabaseHelper dbHelper = DatabaseHelper.getInstance(this);
        groupChatDao = new GroupChatDao(dbHelper);
        contactDao = new ContactDao(dbHelper);

        // Setup RecyclerView
        recyclerViewGroups = findViewById(R.id.recyclerViewGroups);
        recyclerViewGroups.setLayoutManager(new LinearLayoutManager(this));
        
        groupAdapter = new GroupAdapter(groupChatDao.getAllGroupChats(), group -> {
            // Navigate to GroupDetailsActivity
            Intent intent = new Intent(GroupsActivity.this, GroupDetailsActivity.class);
            intent.putExtra("group", group);
            startActivity(intent);
        });
        recyclerViewGroups.setAdapter(groupAdapter);

        loadGroups();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadGroups();
    }

    private void loadGroups() {
        List<GroupChat> groups = groupChatDao.getAllGroupChats();
        groupAdapter.updateGroups(groups);
    }
}

