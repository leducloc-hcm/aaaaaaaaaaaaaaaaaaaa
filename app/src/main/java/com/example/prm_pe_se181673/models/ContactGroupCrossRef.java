package com.example.prm_pe_se181673.models;

/**
 * Junction table for many-to-many relationship between Contact and GroupChat
 */
public class ContactGroupCrossRef {
    private String contactUuid;
    private String groupChatUuid;

    public ContactGroupCrossRef() {
    }

    public ContactGroupCrossRef(String contactUuid, String groupChatUuid) {
        this.contactUuid = contactUuid;
        this.groupChatUuid = groupChatUuid;
    }

    public String getContactUuid() {
        return contactUuid;
    }

    public void setContactUuid(String contactUuid) {
        this.contactUuid = contactUuid;
    }

    public String getGroupChatUuid() {
        return groupChatUuid;
    }

    public void setGroupChatUuid(String groupChatUuid) {
        this.groupChatUuid = groupChatUuid;
    }
}

