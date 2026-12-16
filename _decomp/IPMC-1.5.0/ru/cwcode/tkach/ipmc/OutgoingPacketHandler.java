// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc;

import java.util.Iterator;
import java.util.HashMap;

public abstract class OutgoingPacketHandler<C, P extends Packet, S>
{
    protected S source;
    protected HashMap<String, Class<? extends Packet>> registeredOutgoingPackets;
    
    public OutgoingPacketHandler(final S source) {
        this.registeredOutgoingPackets = new HashMap<String, Class<? extends Packet>>();
        this.source = source;
    }
    
    public void register(final String channel, final Class<? extends Packet> packetClass) {
        this.registeredOutgoingPackets.putIfAbsent(channel, packetClass);
    }
    
    public boolean isRegistered(final String channel) {
        return this.registeredOutgoingPackets.containsKey(channel);
    }
    
    public void unregister(final String channel) {
        this.registeredOutgoingPackets.remove(channel);
    }
    
    public abstract void send(final P p0, final C p1);
    
    public void onShutdown() {
        for (final String channel : this.registeredOutgoingPackets.keySet()) {
            this.unregister(channel);
        }
    }
}
