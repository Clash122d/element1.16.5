// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.status.in.ping;

import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketStatusPing extends WrappedPacket
{
    private static int Vulcan_i;
    
    public WrappedPacketStatusPing(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public long Vulcan_Q(final Object[] array) {
        return this.readLong(0);
    }
    
    public void Vulcan_h(final Object[] array) {
        this.writeLong(0, (long)array[0]);
    }
    
    public static void Vulcan_z(final int vulcan_i) {
        WrappedPacketStatusPing.Vulcan_i = vulcan_i;
    }
    
    public static int Vulcan_H() {
        return WrappedPacketStatusPing.Vulcan_i;
    }
    
    public static int Vulcan_R() {
        final int vulcan_H = Vulcan_H();
        try {
            if (vulcan_H == 0) {
                return 63;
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
    
    static {
        if (Vulcan_R() == 0) {
            Vulcan_z(94);
        }
    }
}
