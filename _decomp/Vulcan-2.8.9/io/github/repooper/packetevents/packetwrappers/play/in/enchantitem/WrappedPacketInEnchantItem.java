// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.enchantitem;

import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInEnchantItem extends WrappedPacket
{
    private static String[] Vulcan_P;
    
    public WrappedPacketInEnchantItem(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public int Vulcan_s(final Object[] array) {
        return this.readInt(0);
    }
    
    public void Vulcan_i(final Object[] array) {
        this.writeInt(0, (int)array[0]);
    }
    
    public int Vulcan_X(final Object[] array) {
        return this.readInt(1);
    }
    
    public void Vulcan_z(final Object[] array) {
        this.writeInt(1, (int)array[0]);
    }
    
    public static void Vulcan_H(final String[] vulcan_P) {
        WrappedPacketInEnchantItem.Vulcan_P = vulcan_P;
    }
    
    public static String[] Vulcan_K() {
        return WrappedPacketInEnchantItem.Vulcan_P;
    }
    
    static {
        if (Vulcan_K() != null) {
            Vulcan_H(new String[4]);
        }
    }
}
