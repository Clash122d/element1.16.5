// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import ru.elementcraft.commons.__libraries__.org.redisson.api.NodeType;
import java.net.InetSocketAddress;

public interface ConnectionListener
{
    @Deprecated
    void onConnect(final InetSocketAddress p0);
    
    default void onConnect(final InetSocketAddress addr, final NodeType nodeType) {
        this.onConnect(addr);
    }
    
    @Deprecated
    void onDisconnect(final InetSocketAddress p0);
    
    default void onDisconnect(final InetSocketAddress addr, final NodeType nodeType) {
        this.onDisconnect(addr);
    }
}
