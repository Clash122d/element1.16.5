// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class StreamingEventAuthor
{
    @SerializedName("id")
    private Integer id;
    @SerializedName("platform")
    private StreamingPlatform platform;
    
    public Integer getId() {
        return this.id;
    }
    
    public StreamingPlatform getPlatform() {
        return this.platform;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("StreamingEventAuthor{");
        sb.append("id=").append(this.id);
        sb.append(", platform=").append(this.platform);
        sb.append('}');
        return sb.toString();
    }
}
