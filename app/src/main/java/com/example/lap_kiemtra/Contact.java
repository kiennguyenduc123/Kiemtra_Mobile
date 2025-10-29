package com.example.lap_kiemtra;

import org.json.JSONObject;

public class Contact {
    private String name, phone, email;

    public Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    public JSONObject toJSON() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("name", name);
            obj.put("phone", phone);
            obj.put("email", email);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return obj;
    }

    public static Contact fromJSON(JSONObject obj) {
        try {
            String name = obj.getString("name");
            String phone = obj.getString("phone");
            String email = obj.getString("email");
            return new Contact(name, phone, email);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
