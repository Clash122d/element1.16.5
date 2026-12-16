// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packettype;

public class PacketTypeClasses$Play
{
    private static int[] Vulcan_N;
    
    public static void Vulcan_o(final int[] vulcan_N) {
        PacketTypeClasses$Play.Vulcan_N = vulcan_N;
    }
    
    public static int[] Vulcan_K() {
        return PacketTypeClasses$Play.Vulcan_N;
    }
    
    static {
        if (Vulcan_K() == null) {
            Vulcan_o(new int[4]);
        }
    }
}
