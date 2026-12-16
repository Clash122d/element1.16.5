// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.blockplace;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.vector.Vector3f;
import org.bukkit.inventory.ItemStack;
import io.github.repooper.packetevents.utils.vector.Vector3i;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

final class WrappedPacketInBlockPlace_1_7_10 extends WrappedPacket
{
    private static final long b;
    
    WrappedPacketInBlockPlace_1_7_10(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public Vector3i Vulcan_o(final Object[] array) {
        return new Vector3i(this.readInt(0), this.readInt(1), this.readInt(2));
    }
    
    public void Vulcan_i(final Object[] array) {
        final Vector3i vector3i = (Vector3i)array[0];
        this.writeInt(0, vector3i.x);
        this.writeInt(1, vector3i.y);
        this.writeInt(2, vector3i.z);
    }
    
    public int Vulcan_N(final Object[] array) {
        return this.readInt(3);
    }
    
    public void Vulcan_V(final Object[] array) {
        this.writeInt(3, (int)array[0]);
    }
    
    public ItemStack Vulcan_z(final Object[] array) {
        return this.Vulcan_R(new Object[] { 0 });
    }
    
    public void Vulcan_o(final Object[] array) {
        this.Vulcan_O(new Object[] { 0, array[0], WrappedPacketInBlockPlace_1_7_10.b ^ (long)array[1] ^ 0x5E647E47DA64L });
    }
    
    public Vector3f Vulcan_u(final Object[] array) {
        return new Vector3f(this.readFloat(0), this.readFloat(1), this.readFloat(2));
    }
    
    public void Vulcan_C(final Object[] array) {
        final Vector3f vector3f = (Vector3f)array[0];
        this.writeFloat(0, vector3f.x);
        this.writeFloat(1, vector3f.y);
        this.writeFloat(2, vector3f.z);
    }
    
    static {
        b = Vulcan_a.a(8075329524127769200L, -8101753191848203200L, MethodHandles.lookup().lookupClass()).a(33349826729422L);
    }
}
