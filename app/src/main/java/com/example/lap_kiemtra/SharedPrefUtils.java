package com.example.lap_kiemtra;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;

public class SharedPrefUtils {

    private static final String PREF_NAME = "contacts_pref";
    private static final String KEY_CONTACTS = "contacts";

    public static void saveContacts(Context context, ArrayList<Contact> contacts) {
        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();

        JSONArray jsonArray = new JSONArray();
        for (Contact c : contacts) {
            jsonArray.put(c.toJSON());
        }

        editor.putString(KEY_CONTACTS, jsonArray.toString());
        editor.apply();
    }

    public static ArrayList<Contact> getContacts(Context context) {
        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String jsonString = sp.getString(KEY_CONTACTS, null);

        ArrayList<Contact> contacts = new ArrayList<>();
        if (jsonString != null) {
            try {
                JSONArray jsonArray = new JSONArray(jsonString);
                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject obj = jsonArray.getJSONObject(i);
                    Contact c = Contact.fromJSON(obj);
                    if (c != null) contacts.add(c);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return contacts;
    }
}
