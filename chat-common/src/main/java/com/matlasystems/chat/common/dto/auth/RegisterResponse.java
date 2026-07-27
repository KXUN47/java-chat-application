/*
Returns the result of a successful registration 
*/

package com.matlasystems.chat.common.dto.auth;

public class RegisterResponse {

    private Long id;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String status;
    private String message;

    public RegisterResponse() {

        // Required by Jackson 
    }

    public RegisterResponse(Long id,
                            String username,
                            String firstName,
                            String lastName,
                            String email,
                            String status,
                            String message) {

        this.id = id;
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.status = status;
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}