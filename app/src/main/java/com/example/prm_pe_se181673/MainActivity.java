package com.example.prm_pe_se181673;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Redirect to ContactsActivity
        Intent intent = new Intent(this, ContactsActivity.class);
        startActivity(intent);
        finish();
    }
}