// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class StreamingCallbackMessage
{
    @SerializedName("code")
    private Integer code;
    @SerializedName("service_message")
    private StreamingServiceMessage serviceMessage;
    @SerializedName("event")
    private StreamingEvent event;
    
    public Integer getCode() {
        return this.code;
    }
    
    public StreamingServiceMessage getServiceMessage() {
        return this.serviceMessage;
    }
    
    public StreamingEvent getEvent() {
        return this.event;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("StreamingCallbackMessage{");
        sb.append("code=").append(this.code);
        sb.append(", serviceMessage=").append(this.serviceMessage);
        sb.append(", event=").append(this.event);
        sb.append('}');
        return sb.toString();
    }
}
