// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.itemname;

import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInItemName extends WrappedPacket
{
    private static boolean Vulcan_o;
    
    public WrappedPacketInItemName(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public String Vulcan_d(final Object[] array) {
        return this.readString(0);
    }
    
    @Override
    public void Vulcan_c(final Object[] array) {
        this.writeString(0, (String)array[0]);
    }
    
    public static void Vulcan_q(final boolean vulcan_o) {
        WrappedPacketInItemName.Vulcan_o = vulcan_o;
    }
    
    public static boolean Vulcan_m() {
        return WrappedPacketInItemName.Vulcan_o;
    }
    
    public static boolean Vulcan_o() {
        final boolean vulcan_m = Vulcan_m();
        try {
            if (!vulcan_m) {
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
        if (Vulcan_o()) {
            Vulcan_q(true);
        }
    }
}
