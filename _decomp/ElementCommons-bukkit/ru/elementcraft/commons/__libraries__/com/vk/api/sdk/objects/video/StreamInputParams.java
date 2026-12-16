// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StreamInputParams implements Validable
{
    @SerializedName("key")
    private String key;
    @SerializedName("okmp_url")
    private URI okmpUrl;
    @SerializedName("url")
    private URI url;
    @SerializedName("webrtc_url")
    private URI webrtcUrl;
    
    public String getKey() {
        return this.key;
    }
    
    public StreamInputParams setKey(final String key) {
        this.key = key;
        return this;
    }
    
    public URI getOkmpUrl() {
        return this.okmpUrl;
    }
    
    public StreamInputParams setOkmpUrl(final URI okmpUrl) {
        this.okmpUrl = okmpUrl;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public StreamInputParams setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    public URI getWebrtcUrl() {
        return this.webrtcUrl;
    }
    
    public StreamInputParams setWebrtcUrl(final URI webrtcUrl) {
        this.webrtcUrl = webrtcUrl;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.webrtcUrl, this.okmpUrl, this.key, this.url);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StreamInputParams streamInputParams = (StreamInputParams)o;
        return Objects.equals(this.webrtcUrl, streamInputParams.webrtcUrl) && Objects.equals(this.okmpUrl, streamInputParams.okmpUrl) && Objects.equals(this.key, streamInputParams.key) && Objects.equals(this.url, streamInputParams.url);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StreamInputParams{");
        sb.append("webrtcUrl=").append(this.webrtcUrl);
        sb.append(", okmpUrl=").append(this.okmpUrl);
        sb.append(", key='").append(this.key).append("'");
        sb.append(", url=").append(this.url);
        sb.append('}');
        return sb.toString();
    }
}
