// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenModalButtonModalContent implements Validable
{
    @SerializedName("text")
    private String text;
    @SerializedName("title")
    private String title;
    
    public String getText() {
        return this.text;
    }
    
    public UnblockScreenModalButtonModalContent setText(final String text) {
        this.text = text;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public UnblockScreenModalButtonModalContent setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.text, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenModalButtonModalContent unblockScreenModalButtonModalContent = (UnblockScreenModalButtonModalContent)o;
        return Objects.equals(this.text, unblockScreenModalButtonModalContent.text) && Objects.equals(this.title, unblockScreenModalButtonModalContent.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenModalButtonModalContent{");
        sb.append("text='").append(this.text).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
