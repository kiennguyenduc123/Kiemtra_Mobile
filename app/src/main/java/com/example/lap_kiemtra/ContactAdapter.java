package com.example.lap_kiemtra;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final int TYPE_HEADER = 0;
    private final int TYPE_CONTACT = 1;

    private List<Item> itemList;
    private List<Item> itemListFull;

    public ContactAdapter(List<Item> items) {
        this.itemList = items;
        this.itemListFull = new ArrayList<>(items);
    }

    @Override
    public int getItemViewType(int position) {
        return itemList.get(position).isHeader ? TYPE_HEADER : TYPE_CONTACT;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_HEADER) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.activity_item_header, parent, false);
            return new HeaderViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.activity_item_contact, parent, false);
            return new ContactViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Item item = itemList.get(position);
        if (item.isHeader) {
            ((HeaderViewHolder) holder).tvHeader.setText(item.header);
        } else {
            Contact c = item.contact;
            ContactViewHolder vh = (ContactViewHolder) holder;
            vh.tvName.setText(c.getName());
            vh.tvPhone.setText(c.getPhone());
            vh.tvEmail.setText(c.getEmail());
        }
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public void filter(String text) {
        text = text.toLowerCase();
        List<Item> filtered = new ArrayList<>();
        char lastHeader = 0;

        for (Item i : itemListFull) {
            if (!i.isHeader) {
                if (i.contact.getName().toLowerCase().contains(text)) {
                    char header = Character.toUpperCase(i.contact.getName().charAt(0));
                    if (header != lastHeader) {
                        filtered.add(new Item(String.valueOf(header)));
                        lastHeader = header;
                    }
                    filtered.add(new Item(i.contact));
                }
            }
        }

        itemList.clear();
        itemList.addAll(filtered);
        notifyDataSetChanged();
    }

    static class HeaderViewHolder extends RecyclerView.ViewHolder {
        TextView tvHeader;
        public HeaderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHeader = itemView.findViewById(R.id.tvHeader);
        }
    }

    static class ContactViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPhone, tvEmail;
        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvPhone = itemView.findViewById(R.id.tvPhone);
            tvEmail = itemView.findViewById(R.id.tvEmail);
        }
    }
}
