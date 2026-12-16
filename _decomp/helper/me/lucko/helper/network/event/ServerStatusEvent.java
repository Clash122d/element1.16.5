// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network.event;

import java.util.Objects;
import me.lucko.helper.network.Server;

public class ServerStatusEvent implements NetworkEvent
{
    private final Server server;
    
    public ServerStatusEvent(final Server server) {
        this.server = Objects.requireNonNull(server, "server");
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
        final ServerStatusEvent that = (ServerStatusEvent)o;
        return this.server.equals(that.server);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.server);
    }
    
    @Override
    public String toString() {
        return "ServerStatusEvent{server=" + this.server + '}';
    }
}
