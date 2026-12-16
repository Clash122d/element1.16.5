// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.difficultychange;

import io.github.repooper.packetevents.utils.world.Difficulty;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketInDifficultyChange extends WrappedPacket
{
    private static boolean Vulcan_K;
    
    public WrappedPacketInDifficultyChange(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public Difficulty Vulcan_o(final Object[] array) {
        return this.Vulcan_s(new Object[] { 0 });
    }
    
    public void Vulcan_r(final Object[] array) {
        this.Vulcan_t(new Object[] { 0, array[0] });
    }
    
    public static void Vulcan_O(final boolean vulcan_K) {
        WrappedPacketInDifficultyChange.Vulcan_K = vulcan_K;
    }
    
    public static boolean Vulcan_Y() {
        return WrappedPacketInDifficultyChange.Vulcan_K;
    }
    
    public static boolean Vulcan_k() {
        final boolean vulcan_Y = Vulcan_Y();
        try {
            if (!vulcan_Y) {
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
        if (!Vulcan_k()) {
            Vulcan_O(true);
        }
    }
}
