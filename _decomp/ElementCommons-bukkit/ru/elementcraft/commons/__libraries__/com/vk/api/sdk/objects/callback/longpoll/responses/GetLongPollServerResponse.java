// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.longpoll.responses;

import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class GetLongPollServerResponse
{
    @SerializedName("key")
    private String key;
    @SerializedName("server")
    private URI server;
    @SerializedName("ts")
    private String ts;
    
    public String getKey() {
        return this.key;
    }
    
    public URI getServer() {
        return this.server;
    }
    
    public String getTs() {
        return this.ts;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetLongPollServerResponse that = (GetLongPollServerResponse)o;
        return Objects.equals(this.key, that.key) && Objects.equals(this.server, that.server) && Objects.equals(this.ts, that.ts);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.key, this.server, this.ts);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("GetLongPollServerResponse{");
        sb.append("key='").append(this.key).append('\'');
        sb.append(", server='").append(this.server.toString()).append('\'');
        sb.append(", ts=").append(this.ts);
        sb.append('}');
        return sb.toString();
    }
}
