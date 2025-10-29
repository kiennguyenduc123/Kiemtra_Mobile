package com.example.lap_kiemtra;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class AddContactActivity extends AppCompatActivity {

    private EditText etName, etPhone, etEmail;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> saveContact());
    }

    private void saveContact() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (!name.isEmpty() && !phone.isEmpty() && !email.isEmpty()) {
            ArrayList<Contact> contacts = SharedPrefUtils.getContacts(this);
            contacts.add(new Contact(name, phone, email));
            SharedPrefUtils.saveContacts(this, contacts);

            Toast.makeText(this, "Đã lưu contact", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
        }
    }
}
