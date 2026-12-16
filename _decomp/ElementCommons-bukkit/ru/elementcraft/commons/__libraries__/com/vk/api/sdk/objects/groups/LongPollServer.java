// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LongPollServer implements Validable
{
    @SerializedName("key")
    @Required
    private String key;
    @SerializedName("server")
    @Required
    private URI server;
    @SerializedName("ts")
    @Required
    private String ts;
    
    public String getKey() {
        return this.key;
    }
    
    public LongPollServer setKey(final String key) {
        this.key = key;
        return this;
    }
    
    public URI getServer() {
        return this.server;
    }
    
    public LongPollServer setServer(final URI server) {
        this.server = server;
        return this;
    }
    
    public String getTs() {
        return this.ts;
    }
    
    public LongPollServer setTs(final String ts) {
        this.ts = ts;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.server, this.key, this.ts);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LongPollServer longPollServer = (LongPollServer)o;
        return Objects.equals(this.server, longPollServer.server) && Objects.equals(this.key, longPollServer.key) && Objects.equals(this.ts, longPollServer.ts);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LongPollServer{");
        sb.append("server=").append(this.server);
        sb.append(", key='").append(this.key).append("'");
        sb.append(", ts='").append(this.ts).append("'");
        sb.append('}');
        return sb.toString();
    }
}
