// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.teleportaccept;

import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInTeleportAccept extends WrappedPacket
{
    private static int[] Vulcan_M;
    
    public WrappedPacketInTeleportAccept(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public int Vulcan_w(final Object[] array) {
        return this.readInt(0);
    }
    
    public void Vulcan_V(final Object[] array) {
        this.writeInt(0, (int)array[0]);
    }
    
    public static void Vulcan_l(final int[] vulcan_M) {
        WrappedPacketInTeleportAccept.Vulcan_M = vulcan_M;
    }
    
    public static int[] Vulcan_u() {
        return WrappedPacketInTeleportAccept.Vulcan_M;
    }
    
    static {
        if (Vulcan_u() != null) {
            Vulcan_l(new int[3]);
        }
    }
}
