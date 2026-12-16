// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class KeyboardButtonActionOpenLink implements KeyboardButtonPropertyAction, Validable
{
    @SerializedName("label")
    @Required
    private String label;
    @SerializedName("link")
    @Required
    private String link;
    @SerializedName("payload")
    private String payload;
    @SerializedName("type")
    @Required
    private KeyboardButtonActionOpenLinkType type;
    
    public String getLabel() {
        return this.label;
    }
    
    public KeyboardButtonActionOpenLink setLabel(final String label) {
        this.label = label;
        return this;
    }
    
    public String getLink() {
        return this.link;
    }
    
    public KeyboardButtonActionOpenLink setLink(final String link) {
        this.link = link;
        return this;
    }
    
    public String getPayload() {
        return this.payload;
    }
    
    public KeyboardButtonActionOpenLink setPayload(final String payload) {
        this.payload = payload;
        return this;
    }
    
    public KeyboardButtonActionOpenLinkType getType() {
        return this.type;
    }
    
    public KeyboardButtonActionOpenLink setType(final KeyboardButtonActionOpenLinkType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.payload, this.link, this.label, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final KeyboardButtonActionOpenLink keyboardButtonActionOpenLink = (KeyboardButtonActionOpenLink)o;
        return Objects.equals(this.payload, keyboardButtonActionOpenLink.payload) && Objects.equals(this.link, keyboardButtonActionOpenLink.link) && Objects.equals(this.label, keyboardButtonActionOpenLink.label) && Objects.equals(this.type, keyboardButtonActionOpenLink.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("KeyboardButtonActionOpenLink{");
        sb.append("payload='").append(this.payload).append("'");
        sb.append(", link='").append(this.link).append("'");
        sb.append(", label='").append(this.label).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
