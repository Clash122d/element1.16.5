// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network.event;

import javax.annotation.Nullable;
import java.util.Objects;

public class ServerDisconnectEvent implements NetworkEvent
{
    private final String id;
    private final String reason;
    
    public ServerDisconnectEvent(final String id) {
        this(id, null);
    }
    
    public ServerDisconnectEvent(final String id, final String reason) {
        this.id = Objects.requireNonNull(id, "id");
        this.reason = reason;
    }
    
    public String getId() {
        return this.id;
    }
    
    @Nullable
    public String getReason() {
        return this.reason;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ServerDisconnectEvent that = (ServerDisconnectEvent)o;
        return this.id.equals(that.id) && Objects.equals(this.reason, that.reason);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.reason);
    }
    
    @Override
    public String toString() {
        return "ServerDisconnectEvent{id=" + this.id + ", reason=" + this.reason + '}';
    }
}
