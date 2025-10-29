package com.example.lap_kiemtra;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvContacts;
    private ContactAdapter adapter;
    private List<Item> itemList;
    private EditText etSearch;
    private FloatingActionButton fabAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvContacts = findViewById(R.id.rvContacts);
        etSearch = findViewById(R.id.etSearch);
        fabAdd = findViewById(R.id.fabAdd);

        loadContacts();

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filter(s.toString());
            }
            @Override
            public void afterTextChanged(Editable s) { }
        });

        fabAdd.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AddContactActivity.class)));
    }

    private void loadContacts() {
        ArrayList<Contact> contacts = SharedPrefUtils.getContacts(this);
        Collections.sort(contacts, (c1, c2) -> c1.getName().compareToIgnoreCase(c2.getName()));

        itemList = new ArrayList<>();
        char lastHeader = 0;
        for (Contact c : contacts) {
            char header = Character.toUpperCase(c.getName().charAt(0));
            if (header != lastHeader) {
                itemList.add(new Item(String.valueOf(header)));
                lastHeader = header;
            }
            itemList.add(new Item(c));
        }

        adapter = new ContactAdapter(itemList);
        rvContacts.setLayoutManager(new LinearLayoutManager(this));
        rvContacts.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadContacts();
    }
}
