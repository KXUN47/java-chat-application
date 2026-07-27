package com.matlasystems.chat.common.dto.auth;

/**
 * Represents the authentication result returned after a successful login.
 */
public class LoginResponse {

    private String accessToken;
    private String refreshToken;
    private String tokenType = "Bearer";

    /**
     * Default constructor required by Jackson for JSON deserialization.
     */
    public LoginResponse() {
        // Required by Jackson
    }

    /**
     * Creates a login response.
     *
     * @param accessToken  JWT access token
     * @param refreshToken JWT refresh token
     * @param tokenType    Authentication scheme (typically "Bearer")
     */
    public LoginResponse(String accessToken, String refreshToken, String tokenType) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.tokenType = tokenType;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }
}