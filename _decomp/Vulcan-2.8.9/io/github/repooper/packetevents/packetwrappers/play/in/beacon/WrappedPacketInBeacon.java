// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.beacon;

import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInBeacon extends WrappedPacket
{
    private static boolean Vulcan_C;
    
    public WrappedPacketInBeacon(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public int Vulcan_H(final Object[] array) {
        return this.readInt(0);
    }
    
    public void Vulcan_R(final Object[] array) {
        this.writeInt(0, (int)array[0]);
    }
    
    public int Vulcan_W(final Object[] array) {
        return this.readInt(1);
    }
    
    public void Vulcan_i(final Object[] array) {
        this.writeInt(1, (int)array[0]);
    }
    
    public static void Vulcan_a(final boolean vulcan_C) {
        WrappedPacketInBeacon.Vulcan_C = vulcan_C;
    }
    
    public static boolean Vulcan_q() {
        return WrappedPacketInBeacon.Vulcan_C;
    }
    
    public static boolean Vulcan_L() {
        final boolean vulcan_q = Vulcan_q();
        try {
            if (!vulcan_q) {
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
        if (!Vulcan_q()) {
            Vulcan_a(true);
        }
    }
}
