// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.net.InetSocketAddress;
import java.util.concurrent.ConcurrentMap;

public class ConnectionEventsHub
{
    private final ConcurrentMap<InetSocketAddress, Status> maps;
    private final Map<Integer, ConnectionListener> listenersMap;
    
    public ConnectionEventsHub() {
        this.maps = new ConcurrentHashMap<InetSocketAddress, Status>();
        this.listenersMap = new ConcurrentHashMap<Integer, ConnectionListener>();
    }
    
    public int addListener(final ConnectionListener listener) {
        final int id = System.identityHashCode(listener);
        this.listenersMap.put(id, listener);
        return id;
    }
    
    public void removeListener(final int listenerId) {
        this.listenersMap.remove(listenerId);
    }
    
    public void fireConnect(final InetSocketAddress addr, final NodeType nodeType) {
        if (this.maps.get(addr) == Status.CONNECTED) {
            return;
        }
        if (this.maps.putIfAbsent(addr, Status.CONNECTED) == null || this.maps.replace(addr, Status.DISCONNECTED, Status.CONNECTED)) {
            for (final ConnectionListener listener : this.listenersMap.values()) {
                listener.onConnect(addr, nodeType);
            }
        }
    }
    
    public void fireDisconnect(final InetSocketAddress addr, final NodeType nodeType) {
        if (addr == null || this.maps.get(addr) == Status.DISCONNECTED) {
            return;
        }
        if (this.maps.replace(addr, Status.CONNECTED, Status.DISCONNECTED)) {
            for (final ConnectionListener listener : this.listenersMap.values()) {
                listener.onDisconnect(addr, nodeType);
            }
        }
    }
    
    public enum Status
    {
        CONNECTED, 
        DISCONNECTED;
    }
}
