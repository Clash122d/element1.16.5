// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.setcreativeslot;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import org.bukkit.inventory.ItemStack;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInSetCreativeSlot extends WrappedPacket
{
    private static int Vulcan_y;
    private static final long b;
    
    public WrappedPacketInSetCreativeSlot(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public int Vulcan_N(final Object[] array) {
        return this.readInt(0);
    }
    
    public void Vulcan_x(final Object[] array) {
        this.writeInt(0, (int)array[0]);
    }
    
    public ItemStack Vulcan_N(final Object[] array) {
        return this.Vulcan_R(new Object[] { 0 });
    }
    
    public void Vulcan_h(final Object[] array) {
        this.Vulcan_O(new Object[] { 0, array[1], WrappedPacketInSetCreativeSlot.b ^ (long)array[0] ^ 0x44490BEBEEBL });
    }
    
    public static void Vulcan__(final int vulcan_y) {
        WrappedPacketInSetCreativeSlot.Vulcan_y = vulcan_y;
    }
    
    public static int Vulcan_K() {
        return WrappedPacketInSetCreativeSlot.Vulcan_y;
    }
    
    public static int Vulcan_j() {
        final int vulcan_K = Vulcan_K();
        try {
            if (vulcan_K == 0) {
                return 68;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        b = Vulcan_a.a(-8562228479611772508L, 6351102883518749718L, MethodHandles.lookup().lookupClass()).a(43570430618930L);
        if (Vulcan_K() == 0) {
            Vulcan__(29);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
