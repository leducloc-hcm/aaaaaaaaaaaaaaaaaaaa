package com.example.prm_pe_se181673.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.prm_pe_se181673.R;
import com.example.prm_pe_se181673.models.Contact;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ContactSelectableAdapter extends RecyclerView.Adapter<ContactSelectableAdapter.ContactViewHolder> {
    private List<Contact> contacts;

    public ContactSelectableAdapter(List<Contact> contacts) {
        this.contacts = contacts != null ? contacts : new ArrayList<>();
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contact_selectable, parent, false);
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

    public List<Contact> getSelectedContacts() {
        List<Contact> selectedContacts = new ArrayList<>();
        for (Contact contact : contacts) {
            if (contact.isSelected()) {
                selectedContacts.add(contact);
            }
        }
        return selectedContacts;
    }

    class ContactViewHolder extends RecyclerView.ViewHolder {
        private CheckBox checkBox;
        private TextView textViewAvatar;
        private TextView textViewName;
        private TextView textViewPhone;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            checkBox = itemView.findViewById(R.id.checkBoxSelect);
            textViewAvatar = itemView.findViewById(R.id.textViewAvatar);
            textViewName = itemView.findViewById(R.id.textViewContactName);
            textViewPhone = itemView.findViewById(R.id.textViewContactPhone);

            itemView.setOnClickListener(v -> {
                if (getAdapterPosition() != RecyclerView.NO_POSITION) {
                    Contact contact = contacts.get(getAdapterPosition());
                    contact.setSelected(!contact.isSelected());
                    checkBox.setChecked(contact.isSelected());
                }
            });

            checkBox.setOnClickListener(v -> {
                if (getAdapterPosition() != RecyclerView.NO_POSITION) {
                    Contact contact = contacts.get(getAdapterPosition());
                    contact.setSelected(checkBox.isChecked());
                }
            });
        }

        public void bind(Contact contact) {
            textViewName.setText(contact.getName());
            textViewPhone.setText(contact.getPhoneNumber());
            checkBox.setChecked(contact.isSelected());
            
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

