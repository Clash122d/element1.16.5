// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class StreamingError
{
    @SerializedName("error_code")
    private Integer errorCode;
    @SerializedName("message")
    private String message;
    
    public Integer getErrorCode() {
        return this.errorCode;
    }
    
    public String getMessage() {
        return this.message;
    }
}
