// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.difficultylock;

import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketInDifficultyLock extends WrappedPacket
{
    private static int Vulcan_O;
    
    public WrappedPacketInDifficultyLock(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public boolean Vulcan_b(final Object[] array) {
        return this.readBoolean(0);
    }
    
    public void Vulcan_d(final Object[] array) {
        this.writeBoolean(0, (boolean)array[0]);
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketInDifficultyLock.version.Vulcan_E(ServerVersion.v_1_15_2);
    }
    
    public static void Vulcan_r(final int vulcan_O) {
        WrappedPacketInDifficultyLock.Vulcan_O = vulcan_O;
    }
    
    public static int Vulcan_W() {
        return WrappedPacketInDifficultyLock.Vulcan_O;
    }
    
    public static int Vulcan_t() {
        final int vulcan_W = Vulcan_W();
        try {
            if (vulcan_W == 0) {
                return 23;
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
        if (Vulcan_t() == 0) {
            Vulcan_r(2);
        }
    }
}
