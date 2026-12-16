// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects.responses;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects.StreamingError;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class StreamingResponse
{
    @SerializedName("code")
    private Integer code;
    @SerializedName("error")
    private StreamingError error;
    
    public Integer getCode() {
        return this.code;
    }
    
    public StreamingError getError() {
        return this.error;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StreamingResponse that = (StreamingResponse)o;
        return Objects.equals(this.code, that.code) && Objects.equals(this.error, that.error);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.code, this.error);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("StreamingCallbackMessage{");
        sb.append("code=").append(this.code);
        sb.append(", error=").append(this.error);
        sb.append('}');
        return sb.toString();
    }
}
