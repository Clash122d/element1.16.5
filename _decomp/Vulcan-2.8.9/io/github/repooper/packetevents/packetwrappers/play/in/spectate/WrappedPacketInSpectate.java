// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.spectate;

import java.util.UUID;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInSpectate extends WrappedPacket
{
    private static String[] Vulcan_i;
    
    public WrappedPacketInSpectate(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public UUID Vulcan_q(final Object[] array) {
        return (UUID)this.readObject(0, UUID.class);
    }
    
    public void Vulcan_m(final Object[] array) {
        this.writeObject(0, array[0]);
    }
    
    public static void Vulcan_a(final String[] vulcan_i) {
        WrappedPacketInSpectate.Vulcan_i = vulcan_i;
    }
    
    public static String[] Vulcan_Z() {
        return WrappedPacketInSpectate.Vulcan_i;
    }
    
    static {
        if (Vulcan_Z() == null) {
            Vulcan_a(new String[3]);
        }
    }
}
