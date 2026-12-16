// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class StreamingServiceMessage
{
    @SerializedName("message")
    private String message;
    @SerializedName("service_code")
    private Integer serviceCode;
    
    public String getMessage() {
        return this.message;
    }
    
    public Integer getServiceCode() {
        return this.serviceCode;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StreamingServiceMessage that = (StreamingServiceMessage)o;
        return Objects.equals(this.message, that.message) && Objects.equals(this.serviceCode, that.serviceCode);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.message, this.serviceCode);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("StreamingServiceMessage{");
        sb.append("message='").append(this.message).append('\'');
        sb.append(", serviceCode=").append(this.serviceCode);
        sb.append('}');
        return sb.toString();
    }
}
