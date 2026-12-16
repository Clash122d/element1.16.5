// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.oauth;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Error implements Validable
{
    @SerializedName("error")
    @Required
    private String error;
    @SerializedName("error_description")
    @Required
    private String errorDescription;
    @SerializedName("redirect_uri")
    private String redirectUri;
    
    public String getError() {
        return this.error;
    }
    
    public Error setError(final String error) {
        this.error = error;
        return this;
    }
    
    public String getErrorDescription() {
        return this.errorDescription;
    }
    
    public Error setErrorDescription(final String errorDescription) {
        this.errorDescription = errorDescription;
        return this;
    }
    
    public String getRedirectUri() {
        return this.redirectUri;
    }
    
    public Error setRedirectUri(final String redirectUri) {
        this.redirectUri = redirectUri;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.redirectUri, this.errorDescription, this.error);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Error error = (Error)o;
        return Objects.equals(this.errorDescription, error.errorDescription) && Objects.equals(this.redirectUri, error.redirectUri) && Objects.equals(error, error.error);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Error{");
        sb.append("errorDescription='").append(this.errorDescription).append("'");
        sb.append(", redirectUri='").append(this.redirectUri).append("'");
        sb.append(", error='").append(this.error).append("'");
        sb.append('}');
        return sb.toString();
    }
}
