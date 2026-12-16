// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ShortLink implements Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("key")
    private String key;
    @SerializedName("short_url")
    private URI shortUrl;
    @SerializedName("url")
    private URI url;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public ShortLink setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public ShortLink setKey(final String key) {
        this.key = key;
        return this;
    }
    
    public URI getShortUrl() {
        return this.shortUrl;
    }
    
    public ShortLink setShortUrl(final URI shortUrl) {
        this.shortUrl = shortUrl;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public ShortLink setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.accessKey, this.shortUrl, this.key, this.url);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ShortLink shortLink = (ShortLink)o;
        return Objects.equals(this.accessKey, shortLink.accessKey) && Objects.equals(this.key, shortLink.key) && Objects.equals(this.url, shortLink.url) && Objects.equals(this.shortUrl, shortLink.shortUrl);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ShortLink{");
        sb.append("accessKey='").append(this.accessKey).append("'");
        sb.append(", key='").append(this.key).append("'");
        sb.append(", url=").append(this.url);
        sb.append(", shortUrl=").append(this.shortUrl);
        sb.append('}');
        return sb.toString();
    }
}
