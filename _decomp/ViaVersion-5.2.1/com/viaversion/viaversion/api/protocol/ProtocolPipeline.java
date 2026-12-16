// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol;

import java.util.List;
import com.viaversion.viaversion.api.protocol.packet.Direction;
import java.util.Collection;

public interface ProtocolPipeline extends SimpleProtocol
{
    void add(final Protocol p0);
    
    void add(final Collection<Protocol> p0);
    
    boolean contains(final Class<? extends Protocol> p0);
    
    @Deprecated
     <P extends Protocol> P getProtocol(final Class<P> p0);
    
    List<Protocol> pipes(final Class<? extends Protocol> p0, final boolean p1, final Direction p2);
    
    List<Protocol> pipes();
    
    List<Protocol> reversedPipes();
    
    int baseProtocolCount();
    
    boolean hasNonBaseProtocols();
    
    void cleanPipes();
}
