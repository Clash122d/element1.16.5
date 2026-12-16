// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.useitem;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.vector.Vector3i;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.player.Hand;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInUseItem extends WrappedPacket
{
    private static boolean v_1_14;
    private static String[] Vulcan_n;
    private static final long b;
    
    public WrappedPacketInUseItem(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        WrappedPacketInUseItem.v_1_14 = WrappedPacketInUseItem.version.Vulcan_i(ServerVersion.v_1_14);
    }
    
    public Hand Vulcan_d(final Object[] array) {
        return Hand.values()[this.readEnumConstant(0, NMSUtils.enumHandClass).ordinal()];
    }
    
    public void Vulcan_m(final Object[] array) {
        final Hand hand = (Hand)array[0];
        final long n = WrappedPacketInUseItem.b ^ (long)array[1];
        final Enum vulcan_d = EnumUtil.Vulcan_d(new Object[] { NMSUtils.enumHandClass, hand.ordinal() });
        final String[] vulcan_f = Vulcan_f();
        this.writeEnumConstant(0, vulcan_d);
        if (vulcan_f == null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public Vector3i Vulcan_U(final Object[] array) {
        final long n = WrappedPacketInUseItem.b ^ (long)array[0] ^ 0x304639F39BD2L;
        if (WrappedPacketInUseItem.v_1_14) {
            return new WrappedPacket(new NMSPacket(this.readObject(0, NMSUtils.movingObjectPositionBlockClass))).Vulcan_Q(new Object[] { n, 0 });
        }
        return this.Vulcan_Q(new Object[] { n, 0 });
    }
    
    public void Vulcan_C(final Object[] array) {
        final Vector3i vector3i = (Vector3i)array[0];
        final long n = WrappedPacketInUseItem.b ^ (long)array[1];
        final long n2 = n ^ 0x6BD323B1C333L;
        final String[] vulcan_f = Vulcan_f();
        while (true) {
            if (WrappedPacketInUseItem.v_1_14) {
                final WrappedPacket wrappedPacket = new WrappedPacket(new NMSPacket(this.readObject(0, NMSUtils.movingObjectPositionBlockClass)));
                try {
                    wrappedPacket.Vulcan_I(new Object[] { n2, 0, vector3i });
                    if (n >= 0L && vulcan_f == null) {
                        this.Vulcan_I(new Object[] { n2, 0, vector3i });
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final int vulcan_U = AbstractCheck.Vulcan_U();
                    if (n <= 0L || vulcan_U == 0) {
                        Vulcan_f(new String[vulcan_U]);
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
                return;
            }
            continue;
        }
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketInUseItem.version.Vulcan_i(ServerVersion.v_1_9);
    }
    
    public static void Vulcan_f(final String[] vulcan_n) {
        WrappedPacketInUseItem.Vulcan_n = vulcan_n;
    }
    
    public static String[] Vulcan_f() {
        return WrappedPacketInUseItem.Vulcan_n;
    }
    
    static {
        b = Vulcan_a.a(-4840881971444985911L, -5253235745581465008L, MethodHandles.lookup().lookupClass()).a(3498265078993L);
        if (Vulcan_f() == null) {
            Vulcan_f(new String[3]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
