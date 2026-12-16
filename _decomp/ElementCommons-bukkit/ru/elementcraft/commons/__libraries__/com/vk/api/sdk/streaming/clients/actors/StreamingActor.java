// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.clients.actors;

import java.util.Objects;

public class StreamingActor
{
    private String endpoint;
    private String key;
    
    public StreamingActor(final String endpoint, final String key) {
        this.endpoint = endpoint;
        this.key = key;
    }
    
    public String getEndpoint() {
        return this.endpoint;
    }
    
    public String getKey() {
        return this.key;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StreamingActor that = (StreamingActor)o;
        return Objects.equals(this.endpoint, that.endpoint) && Objects.equals(this.key, that.key);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.endpoint, this.key);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("StreamingActor{");
        sb.append("endpoint='").append(this.endpoint).append('\'');
        sb.append(", key='").append(this.key).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
