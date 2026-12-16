// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

public enum PacketState
{
    public static final PacketState STATUS;
    public static final PacketState HANDSHAKING;
    public static final PacketState LOGIN;
    public static final PacketState CONFIG;
    public static final PacketState PLAY;
    
    private PacketState(final String name, final int ordinal) {
    }
    
    static {
        STATUS = new PacketState("STATUS", 0);
        HANDSHAKING = new PacketState("HANDSHAKING", 1);
        LOGIN = new PacketState("LOGIN", 2);
        CONFIG = new PacketState("CONFIG", 3);
        PLAY = new PacketState("PLAY", 4);
    }
}
