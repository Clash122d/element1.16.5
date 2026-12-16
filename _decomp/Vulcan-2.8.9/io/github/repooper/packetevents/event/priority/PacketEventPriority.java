// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event.priority;

@Deprecated
public enum PacketEventPriority
{
    public static final PacketEventPriority LOWEST;
    public static final PacketEventPriority LOW;
    public static final PacketEventPriority NORMAL;
    public static final PacketEventPriority HIGH;
    public static final PacketEventPriority HIGHEST;
    public static final PacketEventPriority MONITOR;
    private static int Vulcan_K;
    
    private PacketEventPriority(final String name, final int ordinal) {
    }
    
    public static PacketEventPriority Vulcan_J(final byte b) {
        return values()[b];
    }
    
    public byte Vulcan_s() {
        return (byte)this.ordinal();
    }
    
    static {
        LOWEST = new PacketEventPriority("LOWEST", 0);
        LOW = new PacketEventPriority("LOW", 1);
        final int n = 0;
        NORMAL = new PacketEventPriority("NORMAL", 2);
        HIGH = new PacketEventPriority("HIGH", 3);
        HIGHEST = new PacketEventPriority("HIGHEST", 4);
        MONITOR = new PacketEventPriority("MONITOR", 5);
        Vulcan_n(n);
    }
    
    public static void Vulcan_n(final int vulcan_K) {
        PacketEventPriority.Vulcan_K = vulcan_K;
    }
    
    public static int Vulcan_B() {
        return PacketEventPriority.Vulcan_K;
    }
    
    public static int Vulcan_d() {
        final int vulcan_B = Vulcan_B();
        try {
            if (vulcan_B == 0) {
                return 61;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
