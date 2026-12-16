// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class KeyboardButtonActionOpenPhoto implements KeyboardButtonPropertyAction, Validable
{
    @SerializedName("type")
    @Required
    private KeyboardButtonActionOpenPhotoType type;
    
    public KeyboardButtonActionOpenPhotoType getType() {
        return this.type;
    }
    
    public KeyboardButtonActionOpenPhoto setType(final KeyboardButtonActionOpenPhotoType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final KeyboardButtonActionOpenPhoto keyboardButtonActionOpenPhoto = (KeyboardButtonActionOpenPhoto)o;
        return Objects.equals(this.type, keyboardButtonActionOpenPhoto.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("KeyboardButtonActionOpenPhoto{");
        sb.append("type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
