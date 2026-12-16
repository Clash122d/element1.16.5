// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ChangePasswordResponse implements Validable
{
    @SerializedName("secret")
    private String secret;
    @SerializedName("token")
    @Required
    private String token;
    
    public String getSecret() {
        return this.secret;
    }
    
    public ChangePasswordResponse setSecret(final String secret) {
        this.secret = secret;
        return this;
    }
    
    public String getToken() {
        return this.token;
    }
    
    public ChangePasswordResponse setToken(final String token) {
        this.token = token;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.secret, this.token);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChangePasswordResponse changePasswordResponse = (ChangePasswordResponse)o;
        return Objects.equals(this.secret, changePasswordResponse.secret) && Objects.equals(this.token, changePasswordResponse.token);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ChangePasswordResponse{");
        sb.append("secret='").append(this.secret).append("'");
        sb.append(", token='").append(this.token).append("'");
        sb.append('}');
        return sb.toString();
    }
}
