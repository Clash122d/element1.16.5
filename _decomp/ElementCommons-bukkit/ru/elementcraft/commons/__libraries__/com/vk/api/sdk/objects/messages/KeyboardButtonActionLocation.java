// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class KeyboardButtonActionLocation implements KeyboardButtonPropertyAction, Validable
{
    @SerializedName("payload")
    private String payload;
    @SerializedName("type")
    @Required
    private KeyboardButtonActionLocationType type;
    
    public String getPayload() {
        return this.payload;
    }
    
    public KeyboardButtonActionLocation setPayload(final String payload) {
        this.payload = payload;
        return this;
    }
    
    public KeyboardButtonActionLocationType getType() {
        return this.type;
    }
    
    public KeyboardButtonActionLocation setType(final KeyboardButtonActionLocationType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.payload, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final KeyboardButtonActionLocation keyboardButtonActionLocation = (KeyboardButtonActionLocation)o;
        return Objects.equals(this.payload, keyboardButtonActionLocation.payload) && Objects.equals(this.type, keyboardButtonActionLocation.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("KeyboardButtonActionLocation{");
        sb.append("payload='").append(this.payload).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
