// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.status;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.audio.Audio;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Status implements Validable
{
    @SerializedName("audio")
    private Audio audio;
    @SerializedName("text")
    @Required
    private String text;
    
    public Audio getAudio() {
        return this.audio;
    }
    
    public Status setAudio(final Audio audio) {
        this.audio = audio;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public Status setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.audio, this.text);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Status status = (Status)o;
        return Objects.equals(this.audio, status.audio) && Objects.equals(this.text, status.text);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Status{");
        sb.append("audio=").append(this.audio);
        sb.append(", text='").append(this.text).append("'");
        sb.append('}');
        return sb.toString();
    }
}
