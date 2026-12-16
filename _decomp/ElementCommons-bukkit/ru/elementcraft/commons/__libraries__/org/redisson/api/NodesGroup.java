// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionListener;

@Deprecated
public interface NodesGroup<N extends Node>
{
    int addConnectionListener(final ConnectionListener p0);
    
    void removeConnectionListener(final int p0);
    
    N getNode(final String p0);
    
    Collection<N> getNodes(final NodeType p0);
    
    Collection<N> getNodes();
    
    boolean pingAll();
    
    boolean pingAll(final long p0, final TimeUnit p1);
}
