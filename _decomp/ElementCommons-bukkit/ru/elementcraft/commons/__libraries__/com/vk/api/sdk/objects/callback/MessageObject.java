// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.Message;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MessageObject implements Validable, CallbackEvent
{
    @SerializedName("client_info")
    private InfoForBots clientInfo;
    @SerializedName("message")
    private Message message;
    
    public InfoForBots getClientInfo() {
        return this.clientInfo;
    }
    
    public MessageObject setClientInfo(final InfoForBots clientInfo) {
        this.clientInfo = clientInfo;
        return this;
    }
    
    public Message getMessage() {
        return this.message;
    }
    
    public MessageObject setMessage(final Message message) {
        this.message = message;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.clientInfo, this.message);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageObject messageObject = (MessageObject)o;
        return Objects.equals(this.clientInfo, messageObject.clientInfo) && Objects.equals(this.message, messageObject.message);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MessageObject{");
        sb.append("clientInfo=").append(this.clientInfo);
        sb.append(", message=").append(this.message);
        sb.append('}');
        return sb.toString();
    }
}
