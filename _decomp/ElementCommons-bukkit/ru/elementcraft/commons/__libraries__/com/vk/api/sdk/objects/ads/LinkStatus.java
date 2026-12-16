// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LinkStatus implements Validable
{
    @SerializedName("description")
    private String description;
    @SerializedName("redirect_url")
    private URI redirectUrl;
    @SerializedName("status")
    @Required
    private String status;
    
    public String getDescription() {
        return this.description;
    }
    
    public LinkStatus setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public URI getRedirectUrl() {
        return this.redirectUrl;
    }
    
    public LinkStatus setRedirectUrl(final URI redirectUrl) {
        this.redirectUrl = redirectUrl;
        return this;
    }
    
    public String getStatus() {
        return this.status;
    }
    
    public LinkStatus setStatus(final String status) {
        this.status = status;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.redirectUrl, this.description, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LinkStatus linkStatus = (LinkStatus)o;
        return Objects.equals(this.description, linkStatus.description) && Objects.equals(this.redirectUrl, linkStatus.redirectUrl) && Objects.equals(this.status, linkStatus.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LinkStatus{");
        sb.append("description='").append(this.description).append("'");
        sb.append(", redirectUrl=").append(this.redirectUrl);
        sb.append(", status='").append(this.status).append("'");
        sb.append('}');
        return sb.toString();
    }
}
