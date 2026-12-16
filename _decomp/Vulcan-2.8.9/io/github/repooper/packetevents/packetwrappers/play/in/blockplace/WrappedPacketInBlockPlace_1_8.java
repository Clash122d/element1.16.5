// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.blockplace;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.vector.Vector3f;
import org.bukkit.inventory.ItemStack;
import io.github.repooper.packetevents.utils.vector.Vector3i;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

final class WrappedPacketInBlockPlace_1_8 extends WrappedPacket
{
    private static final long b;
    
    WrappedPacketInBlockPlace_1_8(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public Vector3i Vulcan_t(final Object[] array) {
        return this.Vulcan_Q(new Object[] { WrappedPacketInBlockPlace_1_8.b ^ (long)array[0] ^ 0x7EA041BB087L, 1 });
    }
    
    public void Vulcan_k(final Object[] array) {
        this.Vulcan_I(new Object[] { WrappedPacketInBlockPlace_1_8.b ^ (long)array[0] ^ 0x39D2AA575FEL, 1, array[1] });
    }
    
    public ItemStack Vulcan_O(final Object[] array) {
        return this.Vulcan_R(new Object[] { 0 });
    }
    
    public void Vulcan_N(final Object[] array) {
        this.Vulcan_O(new Object[] { 0, array[1], WrappedPacketInBlockPlace_1_8.b ^ (long)array[0] ^ 0x33A98E696B60L });
    }
    
    public int Vulcan_N(final Object[] array) {
        return this.readInt(0);
    }
    
    public void Vulcan_r(final Object[] array) {
        this.writeInt(0, (int)array[0]);
    }
    
    public Vector3f Vulcan_O(final Object[] array) {
        return new Vector3f(this.readFloat(0), this.readFloat(1), this.readFloat(2));
    }
    
    public void Vulcan_p(final Object[] array) {
        final long longValue = (long)array[0];
        final Vector3f vector3f = (Vector3f)array[1];
        final long n = WrappedPacketInBlockPlace_1_8.b ^ longValue;
        WrappedPacketInBlockPlace.Vulcan_T();
        this.writeFloat(0, vector3f.x);
        try {
            this.writeFloat(1, vector3f.y);
            this.writeFloat(2, vector3f.z);
            if (AbstractCheck.Vulcan_K() != 0) {
                WrappedPacketInBlockPlace.Vulcan_z(new int[5]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    static {
        b = Vulcan_a.a(7112180565367515896L, -4615279284166995512L, MethodHandles.lookup().lookupClass()).a(10530308809290L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
