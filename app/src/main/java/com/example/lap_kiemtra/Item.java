package com.example.lap_kiemtra;

public class Item {
    public boolean isHeader;
    public String header; // chữ cái A, B, C...
    public Contact contact;

    public Item(String header) {
        this.isHeader = true;
        this.header = header;
    }

    public Item(Contact contact) {
        this.isHeader = false;
        this.contact = contact;
    }
}
