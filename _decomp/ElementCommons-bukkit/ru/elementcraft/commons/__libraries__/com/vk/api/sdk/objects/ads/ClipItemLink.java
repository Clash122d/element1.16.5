// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ClipItemLink implements Validable
{
    @SerializedName("key")
    private String key;
    @SerializedName("text")
    private String text;
    @SerializedName("url")
    private String url;
    
    public String getKey() {
        return this.key;
    }
    
    public ClipItemLink setKey(final String key) {
        this.key = key;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public ClipItemLink setText(final String text) {
        this.text = text;
        return this;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public ClipItemLink setUrl(final String url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.text, this.key, this.url);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ClipItemLink clipItemLink = (ClipItemLink)o;
        return Objects.equals(this.text, clipItemLink.text) && Objects.equals(this.key, clipItemLink.key) && Objects.equals(this.url, clipItemLink.url);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ClipItemLink{");
        sb.append("text='").append(this.text).append("'");
        sb.append(", key='").append(this.key).append("'");
        sb.append(", url='").append(this.url).append("'");
        sb.append('}');
        return sb.toString();
    }
}
