// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event.eventtypes;

import io.github.repooper.packetevents.packetwrappers.NMSPacket;

public abstract class CancellableNMSPacketEvent extends NMSPacketEvent implements CancellableEvent
{
    private boolean cancelled;
    private static boolean Vulcan_I;
    
    public CancellableNMSPacketEvent(final Object o, final NMSPacket nmsPacket) {
        super(o, nmsPacket);
    }
    
    @Override
    public boolean Vulcan_D(final Object[] array) {
        return this.cancelled;
    }
    
    @Override
    public void Vulcan_H(final Object[] array) {
        this.cancelled = (boolean)array[0];
    }
    
    public static void Vulcan_x(final boolean vulcan_I) {
        CancellableNMSPacketEvent.Vulcan_I = vulcan_I;
    }
    
    public static boolean Vulcan_O() {
        return CancellableNMSPacketEvent.Vulcan_I;
    }
    
    public static boolean Vulcan_R() {
        final boolean vulcan_O = Vulcan_O();
        try {
            if (!vulcan_O) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        if (Vulcan_R()) {
            Vulcan_x(true);
        }
    }
}
