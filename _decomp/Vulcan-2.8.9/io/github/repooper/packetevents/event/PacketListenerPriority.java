// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event;

public enum PacketListenerPriority
{
    public static final PacketListenerPriority LOWEST;
    public static final PacketListenerPriority LOW;
    public static final PacketListenerPriority NORMAL;
    public static final PacketListenerPriority HIGH;
    public static final PacketListenerPriority HIGHEST;
    public static final PacketListenerPriority MONITOR;
    
    private PacketListenerPriority(final String name, final int ordinal) {
    }
    
    public static PacketListenerPriority Vulcan_v(final byte b) {
        return values()[b];
    }
    
    public byte Vulcan_z() {
        return (byte)this.ordinal();
    }
    
    static {
        LOWEST = new PacketListenerPriority("LOWEST", 0);
        LOW = new PacketListenerPriority("LOW", 1);
        NORMAL = new PacketListenerPriority("NORMAL", 2);
        HIGH = new PacketListenerPriority("HIGH", 3);
        HIGHEST = new PacketListenerPriority("HIGHEST", 4);
        MONITOR = new PacketListenerPriority("MONITOR", 5);
    }
}
