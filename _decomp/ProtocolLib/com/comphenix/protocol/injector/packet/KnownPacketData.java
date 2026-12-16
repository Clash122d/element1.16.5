// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector.packet;

public final class KnownPacketData
{
    public static final byte[] SCOREBOARD_OBJECTIVE;
    public static final byte[] MAP_CHUNK;
    
    static {
        SCOREBOARD_OBJECTIVE = new byte[] { 4, 84, 101, 115, 116, 1 };
        MAP_CHUNK = new byte[] { 0, 0, 0, 0, 0, 0, 0, 0, 10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
    }
}
