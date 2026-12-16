// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.podcast;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ExternalData implements Validable
{
    @SerializedName("cover")
    private Cover cover;
    @SerializedName("owner_name")
    private String ownerName;
    @SerializedName("owner_url")
    private String ownerUrl;
    @SerializedName("title")
    private String title;
    @SerializedName("url")
    private String url;
    
    public Cover getCover() {
        return this.cover;
    }
    
    public ExternalData setCover(final Cover cover) {
        this.cover = cover;
        return this;
    }
    
    public String getOwnerName() {
        return this.ownerName;
    }
    
    public ExternalData setOwnerName(final String ownerName) {
        this.ownerName = ownerName;
        return this;
    }
    
    public String getOwnerUrl() {
        return this.ownerUrl;
    }
    
    public ExternalData setOwnerUrl(final String ownerUrl) {
        this.ownerUrl = ownerUrl;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public ExternalData setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public ExternalData setUrl(final String url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.cover, this.ownerName, this.title, this.ownerUrl, this.url);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ExternalData externalData = (ExternalData)o;
        return Objects.equals(this.cover, externalData.cover) && Objects.equals(this.ownerUrl, externalData.ownerUrl) && Objects.equals(this.ownerName, externalData.ownerName) && Objects.equals(this.title, externalData.title) && Objects.equals(this.url, externalData.url);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ExternalData{");
        sb.append("cover=").append(this.cover);
        sb.append(", ownerUrl='").append(this.ownerUrl).append("'");
        sb.append(", ownerName='").append(this.ownerName).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append(", url='").append(this.url).append("'");
        sb.append('}');
        return sb.toString();
    }
}
