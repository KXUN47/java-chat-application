/*
Used when updating an existing user profile
 */

package com.matlasystems.chat.common.dto.user;

public class UpdateUserRequest {

    private String firstName;

    private String lastName;

    private String email;

    public UpdateUserRequest() {

        // Required by Jackson 
    }

    public UpdateUserRequest(String firstName,
                             String lastName,
                             String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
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

}