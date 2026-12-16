// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event;

import io.github.repooper.packetevents.event.eventtypes.CallableEvent;

public abstract class PacketEvent implements CallableEvent
{
    private long timestamp;
    private static String[] Vulcan_d;
    
    public PacketEvent() {
        this.timestamp = System.currentTimeMillis();
    }
    
    public long Vulcan_c(final Object[] array) {
        return this.timestamp;
    }
    
    public void Vulcan_m(final Object[] array) {
        this.timestamp = (long)array[0];
    }
    
    public void Vulcan_z(final Object[] array) {
        ((PacketListenerAbstract)array[0]).Vulcan_g(new Object[] { this });
    }
    
    public boolean Vulcan_c(final Object[] array) {
        return false;
    }
    
    public static void Vulcan_P(final String[] vulcan_d) {
        PacketEvent.Vulcan_d = vulcan_d;
    }
    
    public static String[] Vulcan_T() {
        return PacketEvent.Vulcan_d;
    }
    
    static {
        if (Vulcan_T() != null) {
            Vulcan_P(new String[2]);
        }
    }
}
