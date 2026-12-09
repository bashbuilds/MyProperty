package com.example.myproperty;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myproperty.adapters.MessageAdapter;

import java.util.List;

public class AgentChatActivity extends AppCompatActivity {
    private RecyclerView rvMessages;
    private EditText etMessage;
    private PropertyDB db;
    private String propertyId;
    private String ownerEmail;
    private String currentUserEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_agent_chat);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.agent_chat), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // Database
        db = new PropertyDB(this);


        // ==========================
        // VIEWS
        // ==========================

        rvMessages = findViewById(R.id.rvMessages);

        etMessage = findViewById(R.id.etMessage);

        ImageButton btnSend = findViewById(R.id.btnSend);

        ImageView btnBack = findViewById(R.id.btnBack);


        // ==========================
        // GET PROPERTY INFORMATION
        // ==========================

        Intent intent = getIntent();

        propertyId = intent.getStringExtra("PROPERTY_ID");

        String propertyTitle = intent.getStringExtra("PROPERTY_TITLE");

        ownerEmail = intent.getStringExtra("OWNER_EMAIL");


        // ==========================
        // CHECK PROPERTY ID
        // ==========================

        if (propertyId == null || propertyId.isEmpty()) {

            Toast.makeText(this, "Property information is missing", Toast.LENGTH_LONG).show();
            finish();
            return;
        }


        // ==========================
        // GET LOGGED-IN USER
        // ==========================

        SharedPreferences preferences = getSharedPreferences("UserSession", MODE_PRIVATE);

        currentUserEmail = preferences.getString("email", "");


        // ==========================
        // CHECK USER
        // ==========================

        if (currentUserEmail.isEmpty()) {
            Toast.makeText(this, "Please login again", Toast.LENGTH_LONG).show();
            finish();
            return;
        }


        // ==========================
        // RECYCLER VIEW
        // ==========================

        rvMessages.setLayoutManager(new LinearLayoutManager(this));

        // ==========================
        // LOAD MESSAGES
        // ==========================

        loadMessages();


        // ==========================
        // SEND MESSAGE
        // ==========================

        btnSend.setOnClickListener(v -> sendMessage());


        // ==========================
        // BACK
        // ==========================

        btnBack.setOnClickListener(v -> finish());
    }

    private void loadMessages() {

        List<Message> messageList = db.getMessages(propertyId);

        MessageAdapter messageAdapter = new MessageAdapter(this, messageList, currentUserEmail);

        rvMessages.setAdapter(messageAdapter);

        if (!messageList.isEmpty()) {
            rvMessages.scrollToPosition(messageList.size() - 1);
        }
    }

    private void sendMessage() {

        String message = etMessage.getText().toString().trim();

        if (message.isEmpty()) {
            return;
        }

        boolean saved = db.saveMessage(propertyId, currentUserEmail, ownerEmail, message);

        if (saved) {
            etMessage.setText("");
            loadMessages();
        }
    }
}
