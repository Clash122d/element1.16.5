// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.trsel;

import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInTrSel extends WrappedPacket
{
    private static int Vulcan_D;
    
    public WrappedPacketInTrSel(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public int Vulcan_X(final Object[] array) {
        return this.readInt(0);
    }
    
    public void Vulcan_p(final Object[] array) {
        this.writeInt(0, (int)array[0]);
    }
    
    public static void Vulcan_B(final int vulcan_D) {
        WrappedPacketInTrSel.Vulcan_D = vulcan_D;
    }
    
    public static int Vulcan_l() {
        return WrappedPacketInTrSel.Vulcan_D;
    }
    
    public static int Vulcan_o() {
        final int vulcan_l = Vulcan_l();
        try {
            if (vulcan_l == 0) {
                return 27;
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
        if (Vulcan_o() != 0) {
            Vulcan_B(17);
        }
    }
}
