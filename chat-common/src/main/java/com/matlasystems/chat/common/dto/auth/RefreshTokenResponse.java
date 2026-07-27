/*
Returns a new generated access token after validating the refresh token
*/


package com.matlasystems.chat.common.dto.auth;

public class RefreshTokenResponse {

    private String accessToken;
    private String refreshToken;
    private String tokenType;

    public RefreshTokenResponse() {
        // Required by Jackson        
    }

    public RefreshTokenResponse(String accessToken, String refreshToken, String tokenType) {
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