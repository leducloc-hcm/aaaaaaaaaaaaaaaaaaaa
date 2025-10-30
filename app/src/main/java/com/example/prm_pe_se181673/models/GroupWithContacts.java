package com.example.prm_pe_se181673.models;

import java.util.List;

/**
 * Represents a group with its contacts
 */
public class GroupWithContacts {
    private GroupChat groupChat;
    private List<Contact> contacts;

    public GroupWithContacts() {
    }

    public GroupWithContacts(GroupChat groupChat, List<Contact> contacts) {
        this.groupChat = groupChat;
        this.contacts = contacts;
    }

    public GroupChat getGroupChat() {
        return groupChat;
    }

    public void setGroupChat(GroupChat groupChat) {
        this.groupChat = groupChat;
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }
}

