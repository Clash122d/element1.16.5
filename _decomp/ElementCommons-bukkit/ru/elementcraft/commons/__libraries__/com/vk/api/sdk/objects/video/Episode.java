// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Episode implements Validable
{
    @SerializedName("text")
    private String text;
    @SerializedName("time")
    private Integer time;
    
    public String getText() {
        return this.text;
    }
    
    public Episode setText(final String text) {
        this.text = text;
        return this;
    }
    
    public Integer getTime() {
        return this.time;
    }
    
    public Episode setTime(final Integer time) {
        this.time = time;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.text, this.time);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Episode episode = (Episode)o;
        return Objects.equals(this.text, episode.text) && Objects.equals(this.time, episode.time);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Episode{");
        sb.append("text='").append(this.text).append("'");
        sb.append(", time=").append(this.time);
        sb.append('}');
        return sb.toString();
    }
}
