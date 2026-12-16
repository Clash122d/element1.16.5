// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MessageAllow extends Base implements Validable, CallbackEvent
{
    @SerializedName("object")
    @Required
    private MessageAllowObject object;
    
    public MessageAllowObject getObject() {
        return this.object;
    }
    
    public MessageAllow setObject(final MessageAllowObject object) {
        this.object = object;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.object);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageAllow messageAllow = (MessageAllow)o;
        return Objects.equals(this.object, messageAllow.object);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MessageAllow{");
        sb.append("object=").append(this.object);
        sb.append('}');
        return sb.toString();
    }
}
