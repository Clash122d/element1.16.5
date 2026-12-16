// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class UserAuthResponse
{
    @SerializedName("access_token")
    private String accessToken;
    @SerializedName("user_id")
    private Integer userId;
    @SerializedName("expires_in")
    private Integer expiresIn;
    @SerializedName("email")
    private String email;
    @SerializedName("error")
    private String error;
    
    public String getAccessToken() {
        return this.accessToken;
    }
    
    public Integer getUserId() {
        return this.userId;
    }
    
    public Integer getExpiresIn() {
        return this.expiresIn;
    }
    
    public String getEmail() {
        return this.email;
    }
    
    public String getError() {
        return this.error;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserAuthResponse that = (UserAuthResponse)o;
        return Objects.equals(this.accessToken, that.accessToken) && Objects.equals(this.userId, that.userId) && Objects.equals(this.expiresIn, that.expiresIn) && Objects.equals(this.email, that.email) && Objects.equals(this.error, that.error);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.accessToken, this.userId, this.expiresIn, this.email, this.error);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("UserAuthResponse{");
        sb.append("accessToken='").append(this.accessToken).append('\'');
        sb.append(", userId=").append(this.userId);
        sb.append(", expiresIn=").append(this.expiresIn);
        sb.append(", email=").append(this.email);
        sb.append(", error='").append(this.error).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
