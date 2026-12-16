// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LastShortenedLink implements Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("key")
    private String key;
    @SerializedName("short_url")
    private URI shortUrl;
    @SerializedName("timestamp")
    private Integer timestamp;
    @SerializedName("url")
    private URI url;
    @SerializedName("views")
    private Integer views;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public LastShortenedLink setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public LastShortenedLink setKey(final String key) {
        this.key = key;
        return this;
    }
    
    public URI getShortUrl() {
        return this.shortUrl;
    }
    
    public LastShortenedLink setShortUrl(final URI shortUrl) {
        this.shortUrl = shortUrl;
        return this;
    }
    
    public Integer getTimestamp() {
        return this.timestamp;
    }
    
    public LastShortenedLink setTimestamp(final Integer timestamp) {
        this.timestamp = timestamp;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public LastShortenedLink setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    public Integer getViews() {
        return this.views;
    }
    
    public LastShortenedLink setViews(final Integer views) {
        this.views = views;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.accessKey, this.shortUrl, this.key, this.url, this.views, this.timestamp);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LastShortenedLink lastShortenedLink = (LastShortenedLink)o;
        return Objects.equals(this.accessKey, lastShortenedLink.accessKey) && Objects.equals(this.key, lastShortenedLink.key) && Objects.equals(this.url, lastShortenedLink.url) && Objects.equals(this.views, lastShortenedLink.views) && Objects.equals(this.shortUrl, lastShortenedLink.shortUrl) && Objects.equals(this.timestamp, lastShortenedLink.timestamp);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LastShortenedLink{");
        sb.append("accessKey='").append(this.accessKey).append("'");
        sb.append(", key='").append(this.key).append("'");
        sb.append(", url=").append(this.url);
        sb.append(", views=").append(this.views);
        sb.append(", shortUrl=").append(this.shortUrl);
        sb.append(", timestamp=").append(this.timestamp);
        sb.append('}');
        return sb.toString();
    }
}
