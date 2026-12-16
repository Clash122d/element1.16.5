// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.closewindow;

import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInCloseWindow extends WrappedPacket
{
    private static AbstractCheck[] Vulcan_F;
    
    public WrappedPacketInCloseWindow(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public int Vulcan_P(final Object[] array) {
        return this.readInt(0);
    }
    
    public void Vulcan_G(final Object[] array) {
        this.writeInt(0, (int)array[0]);
    }
    
    public static void Vulcan_J(final AbstractCheck[] vulcan_F) {
        WrappedPacketInCloseWindow.Vulcan_F = vulcan_F;
    }
    
    public static AbstractCheck[] Vulcan__() {
        return WrappedPacketInCloseWindow.Vulcan_F;
    }
    
    static {
        if (Vulcan__() == null) {
            Vulcan_J(new AbstractCheck[5]);
        }
    }
}
