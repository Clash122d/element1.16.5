// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.tabcomplete;

import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInTabComplete extends WrappedPacket
{
    private static String Vulcan_d;
    
    public WrappedPacketInTabComplete(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public String Vulcan_Q(final Object[] array) {
        return this.readString(0);
    }
    
    @Override
    public void Vulcan_c(final Object[] array) {
        this.writeString(0, (String)array[0]);
    }
    
    public static void Vulcan_W(final String vulcan_d) {
        WrappedPacketInTabComplete.Vulcan_d = vulcan_d;
    }
    
    public static String Vulcan__() {
        return WrappedPacketInTabComplete.Vulcan_d;
    }
    
    static {
        if (Vulcan__() == null) {
            Vulcan_W("z5YAvb");
        }
    }
}
