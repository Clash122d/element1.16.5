// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.pickitem;

import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInPickItem extends WrappedPacket
{
    private static int Vulcan_I;
    
    public WrappedPacketInPickItem(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public int Vulcan_I(final Object[] array) {
        return this.readInt(0);
    }
    
    public void Vulcan_b(final Object[] array) {
        this.writeInt(0, (int)array[0]);
    }
    
    public static void Vulcan_g(final int vulcan_I) {
        WrappedPacketInPickItem.Vulcan_I = vulcan_I;
    }
    
    public static int Vulcan_s() {
        return WrappedPacketInPickItem.Vulcan_I;
    }
    
    public static int Vulcan_F() {
        final int vulcan_s = Vulcan_s();
        try {
            if (vulcan_s == 0) {
                return 89;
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
        if (Vulcan_s() != 0) {
            Vulcan_g(18);
        }
    }
}
