// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.helditemslot;

import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketInHeldItemSlot extends WrappedPacket
{
    private static String Vulcan_x;
    
    public WrappedPacketInHeldItemSlot(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public int Vulcan_X(final Object[] array) {
        return this.readInt(0);
    }
    
    public void Vulcan_n(final Object[] array) {
        this.writeInt(0, (int)array[0]);
    }
    
    public static void Vulcan_h(final String vulcan_x) {
        WrappedPacketInHeldItemSlot.Vulcan_x = vulcan_x;
    }
    
    public static String Vulcan_N() {
        return WrappedPacketInHeldItemSlot.Vulcan_x;
    }
    
    static {
        if (Vulcan_N() != null) {
            Vulcan_h("uMX5Ac");
        }
    }
}
