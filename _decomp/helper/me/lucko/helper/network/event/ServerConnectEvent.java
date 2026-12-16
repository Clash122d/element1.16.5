// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network.event;

import java.util.Objects;
import me.lucko.helper.network.Server;

public class ServerConnectEvent implements NetworkEvent
{
    private final String id;
    private final Server server;
    
    public ServerConnectEvent(final String id, final Server server) {
        this.id = Objects.requireNonNull(id, "id");
        this.server = Objects.requireNonNull(server, "server");
    }
    
    public String getId() {
        return this.id;
    }
    
    public Server getServer() {
        return this.server;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ServerConnectEvent that = (ServerConnectEvent)o;
        return this.id.equals(that.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }
    
    @Override
    public String toString() {
        return "ServerConnectEvent{id=" + this.id + '}';
    }
}
