// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class KeyboardButtonActionCallback implements KeyboardButtonPropertyAction, Validable
{
    @SerializedName("label")
    @Required
    private String label;
    @SerializedName("payload")
    private String payload;
    @SerializedName("type")
    @Required
    private KeyboardButtonActionCallbackType type;
    
    public String getLabel() {
        return this.label;
    }
    
    public KeyboardButtonActionCallback setLabel(final String label) {
        this.label = label;
        return this;
    }
    
    public String getPayload() {
        return this.payload;
    }
    
    public KeyboardButtonActionCallback setPayload(final String payload) {
        this.payload = payload;
        return this;
    }
    
    public KeyboardButtonActionCallbackType getType() {
        return this.type;
    }
    
    public KeyboardButtonActionCallback setType(final KeyboardButtonActionCallbackType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.payload, this.label, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final KeyboardButtonActionCallback keyboardButtonActionCallback = (KeyboardButtonActionCallback)o;
        return Objects.equals(this.payload, keyboardButtonActionCallback.payload) && Objects.equals(this.label, keyboardButtonActionCallback.label) && Objects.equals(this.type, keyboardButtonActionCallback.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("KeyboardButtonActionCallback{");
        sb.append("payload='").append(this.payload).append("'");
        sb.append(", label='").append(this.label).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
