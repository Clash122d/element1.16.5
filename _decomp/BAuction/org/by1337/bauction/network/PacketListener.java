// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network;

public interface PacketListener
{
    void update(final Packet packetIn);
    
    void connectionLost();
    
    void connectionRestored();
}
