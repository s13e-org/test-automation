package com.se.test_automation.model;

public class Login {
    private String username;
    private String password;
    private int expectedStatus;
    private String expectedMessage;
    
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public int getExpectedStatus() {
        return expectedStatus;
    }
    public void setExpectedStatus(int expectedStatus) {
        this.expectedStatus = expectedStatus;
    }
    public String getExpectedMessage() {
        return expectedMessage;
    }
    public void setExpectedMessage(String expectedMessage) {
        this.expectedMessage = expectedMessage;
    }

    
}
