// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class KeyboardButton implements Validable
{
    @SerializedName("action")
    @Required
    private KeyboardButtonPropertyAction action;
    @SerializedName("color")
    private KeyboardButtonColor color;
    
    public KeyboardButtonPropertyAction getAction() {
        return this.action;
    }
    
    public KeyboardButton setAction(final KeyboardButtonPropertyAction action) {
        this.action = action;
        return this;
    }
    
    public KeyboardButtonColor getColor() {
        return this.color;
    }
    
    public KeyboardButton setColor(final KeyboardButtonColor color) {
        this.color = color;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.color, this.action);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final KeyboardButton keyboardButton = (KeyboardButton)o;
        return Objects.equals(this.color, keyboardButton.color) && Objects.equals(this.action, keyboardButton.action);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("KeyboardButton{");
        sb.append("color='").append(this.color).append("'");
        sb.append(", action=").append(this.action);
        sb.append('}');
        return sb.toString();
    }
}
