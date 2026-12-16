// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StoryItemLink implements Validable
{
    @SerializedName("key")
    private String key;
    @SerializedName("raw_url")
    private String rawUrl;
    @SerializedName("text")
    private String text;
    @SerializedName("url")
    private String url;
    
    public String getKey() {
        return this.key;
    }
    
    public StoryItemLink setKey(final String key) {
        this.key = key;
        return this;
    }
    
    public String getRawUrl() {
        return this.rawUrl;
    }
    
    public StoryItemLink setRawUrl(final String rawUrl) {
        this.rawUrl = rawUrl;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public StoryItemLink setText(final String text) {
        this.text = text;
        return this;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public StoryItemLink setUrl(final String url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.rawUrl, this.text, this.key, this.url);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StoryItemLink storyItemLink = (StoryItemLink)o;
        return Objects.equals(this.text, storyItemLink.text) && Objects.equals(this.key, storyItemLink.key) && Objects.equals(this.rawUrl, storyItemLink.rawUrl) && Objects.equals(this.url, storyItemLink.url);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StoryItemLink{");
        sb.append("text='").append(this.text).append("'");
        sb.append(", key='").append(this.key).append("'");
        sb.append(", rawUrl='").append(this.rawUrl).append("'");
        sb.append(", url='").append(this.url).append("'");
        sb.append('}');
        return sb.toString();
    }
}
