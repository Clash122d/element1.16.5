// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.jigsawgenerate;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.vector.Vector3i;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInJigsawGenerate extends WrappedPacket
{
    private static AbstractCheck[] Vulcan_j;
    private static final long b;
    
    public WrappedPacketInJigsawGenerate(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public Vector3i Vulcan_Y(final Object[] array) {
        return this.Vulcan_Q(new Object[] { WrappedPacketInJigsawGenerate.b ^ (long)array[0] ^ 0x4AFCD0E4ABBDL, 0 });
    }
    
    public void Vulcan_T(final Object[] array) {
        this.Vulcan_I(new Object[] { WrappedPacketInJigsawGenerate.b ^ (long)array[0] ^ 0x2F06934EA0C4L, 0, array[1] });
    }
    
    public int Vulcan_W(final Object[] array) {
        return this.readInt(0);
    }
    
    public void Vulcan_j(final Object[] array) {
        this.writeInt(0, (int)array[0]);
    }
    
    public boolean Vulcan_q(final Object[] array) {
        return this.readBoolean(0);
    }
    
    public void Vulcan_h(final Object[] array) {
        this.writeBoolean(0, (boolean)array[0]);
    }
    
    public static void Vulcan_j(final AbstractCheck[] vulcan_j) {
        WrappedPacketInJigsawGenerate.Vulcan_j = vulcan_j;
    }
    
    public static AbstractCheck[] Vulcan_N() {
        return WrappedPacketInJigsawGenerate.Vulcan_j;
    }
    
    static {
        b = Vulcan_a.a(-5137768115275875196L, -5292478678249989109L, MethodHandles.lookup().lookupClass()).a(61472067007722L);
        if (Vulcan_N() != null) {
            Vulcan_j(new AbstractCheck[4]);
        }
    }
}
