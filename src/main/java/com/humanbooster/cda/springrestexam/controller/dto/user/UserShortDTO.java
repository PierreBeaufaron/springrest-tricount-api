package com.humanbooster.cda.springrestexam.controller.dto.user;

public class UserShortDTO {
    private String id;
    private String username;

    public UserShortDTO(String id, String username) {
        this.id = id;
        this.username = username;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
