// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.timing;

import com.comphenix.protocol.PacketType;

public interface TimingTracker
{
    public static final TimingTracker EMPTY = (packetType, runnable) -> runnable.run();
    
    void track(final PacketType p0, final Runnable p1);
}
