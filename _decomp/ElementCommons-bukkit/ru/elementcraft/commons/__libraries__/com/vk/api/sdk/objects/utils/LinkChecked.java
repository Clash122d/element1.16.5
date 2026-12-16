// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LinkChecked implements Validable
{
    @SerializedName("link")
    private URI link;
    @SerializedName("status")
    private LinkCheckedStatus status;
    
    public URI getLink() {
        return this.link;
    }
    
    public LinkChecked setLink(final URI link) {
        this.link = link;
        return this;
    }
    
    public LinkCheckedStatus getStatus() {
        return this.status;
    }
    
    public LinkChecked setStatus(final LinkCheckedStatus status) {
        this.status = status;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.link, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LinkChecked linkChecked = (LinkChecked)o;
        return Objects.equals(this.link, linkChecked.link) && Objects.equals(this.status, linkChecked.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LinkChecked{");
        sb.append("link=").append(this.link);
        sb.append(", status=").append(this.status);
        sb.append('}');
        return sb.toString();
    }
}
