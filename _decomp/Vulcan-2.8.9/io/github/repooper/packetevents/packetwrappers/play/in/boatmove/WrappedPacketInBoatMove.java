// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.boatmove;

import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketInBoatMove extends WrappedPacket
{
    private static int[] Vulcan_T;
    
    public WrappedPacketInBoatMove(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public boolean Vulcan_N(final Object[] array) {
        return this.readBoolean(0);
    }
    
    public void Vulcan_j(final Object[] array) {
        this.writeBoolean(0, (boolean)array[0]);
    }
    
    public boolean Vulcan_M(final Object[] array) {
        return this.readBoolean(1);
    }
    
    public void Vulcan_l(final Object[] array) {
        this.writeBoolean(1, (boolean)array[0]);
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketInBoatMove.version.Vulcan_E(ServerVersion.v_1_8);
    }
    
    public static void Vulcan_E(final int[] vulcan_T) {
        WrappedPacketInBoatMove.Vulcan_T = vulcan_T;
    }
    
    public static int[] Vulcan_E() {
        return WrappedPacketInBoatMove.Vulcan_T;
    }
    
    static {
        if (Vulcan_E() != null) {
            Vulcan_E(new int[5]);
        }
    }
}
