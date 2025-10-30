package com.example.prm_pe_se181673.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.prm_pe_se181673.R;
import com.example.prm_pe_se181673.models.Contact;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {
    private List<Contact> contacts;
    private OnContactClickListener listener;

    public interface OnContactClickListener {
        void onContactClick(Contact contact);
    }

    public ContactAdapter(List<Contact> contacts, OnContactClickListener listener) {
        this.contacts = contacts != null ? contacts : new ArrayList<>();
        this.listener = listener;
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contact, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = contacts.get(position);
        holder.bind(contact);
    }

    @Override
    public int getItemCount() {
        return contacts.size();
    }

    public void updateContacts(List<Contact> newContacts) {
        this.contacts = newContacts != null ? newContacts : new ArrayList<>();
        notifyDataSetChanged();
    }

    class ContactViewHolder extends RecyclerView.ViewHolder {
        private TextView textViewAvatar;
        private TextView textViewName;
        private TextView textViewPhone;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewAvatar = itemView.findViewById(R.id.textViewAvatar);
            textViewName = itemView.findViewById(R.id.textViewContactName);
            textViewPhone = itemView.findViewById(R.id.textViewContactPhone);

            itemView.setOnClickListener(v -> {
                if (listener != null && getAdapterPosition() != RecyclerView.NO_POSITION) {
                    listener.onContactClick(contacts.get(getAdapterPosition()));
                }
            });
        }

        public void bind(Contact contact) {
            textViewName.setText(contact.getName());
            textViewPhone.setText(contact.getPhoneNumber());
            
            // Set avatar with first letter of name
            String initial = contact.getName() != null && !contact.getName().isEmpty() 
                    ? contact.getName().substring(0, 1).toUpperCase() 
                    : "?";
            textViewAvatar.setText(initial);
            
            // Set random color for avatar
            textViewAvatar.setBackgroundColor(getColorForContact(contact.getName()));
        }

        private int getColorForContact(String name) {
            // Generate consistent color based on name
            int hash = name != null ? name.hashCode() : 0;
            Random random = new Random(hash);
            return Color.rgb(
                    100 + random.nextInt(156),
                    100 + random.nextInt(156),
                    100 + random.nextInt(156)
            );
        }
    }
}

