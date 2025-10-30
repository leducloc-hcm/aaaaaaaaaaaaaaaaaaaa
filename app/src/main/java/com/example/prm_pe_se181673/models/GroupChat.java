package com.example.prm_pe_se181673.models;

import java.io.Serializable;

public class GroupChat implements Serializable {
    private static final long serialVersionUID = 1L;
    private String uuid;
    private String name;
    private String avatar; // Can store as file path or base64 encoded string

    public GroupChat() {
    }

    public GroupChat(String uuid, String name, String avatar) {
        this.uuid = uuid;
        this.name = name;
        this.avatar = avatar;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}

