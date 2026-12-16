// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.blockplace;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import org.bukkit.inventory.ItemStack;
import io.github.repooper.packetevents.utils.vector.Vector3f;
import java.util.Optional;
import io.github.repooper.packetevents.utils.vector.Vector3i;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.player.Direction;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import io.github.repooper.packetevents.utils.player.Hand;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketInBlockPlace extends WrappedPacket
{
    private static boolean newerThan_v_1_8_8;
    private static boolean newerThan_v_1_7_10;
    private static int handEnumIndex;
    private static int[] Vulcan_A;
    private static final long b;
    
    public WrappedPacketInBlockPlace(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        WrappedPacketInBlockPlace.newerThan_v_1_7_10 = WrappedPacketInBlockPlace.version.Vulcan_E(ServerVersion.v_1_7_10);
        WrappedPacketInBlockPlace.newerThan_v_1_8_8 = WrappedPacketInBlockPlace.version.Vulcan_E(ServerVersion.v_1_8_8);
        try {
            this.readObject(1, NMSUtils.enumHandClass);
            WrappedPacketInBlockPlace.handEnumIndex = 1;
        }
        catch (final Exception ex) {
            WrappedPacketInBlockPlace.handEnumIndex = 0;
        }
    }
    
    public Hand Vulcan_X(final Object[] array) {
        final long n = WrappedPacketInBlockPlace.b ^ (long)array[0];
        if (WrappedPacketInBlockPlace.newerThan_v_1_8_8) {
            return Hand.values()[this.readEnumConstant(WrappedPacketInBlockPlace.handEnumIndex, NMSUtils.enumHandClass).ordinal()];
        }
        return Hand.MAIN_HAND;
    }
    
    public void Vulcan_f(final Object[] array) {
        final Hand hand = (Hand)array[0];
        final long n = WrappedPacketInBlockPlace.b ^ (long)array[1];
        if (WrappedPacketInBlockPlace.newerThan_v_1_8_8) {
            this.writeEnumConstant(WrappedPacketInBlockPlace.handEnumIndex, EnumUtil.Vulcan_d(new Object[] { NMSUtils.enumHandClass, hand.ordinal() }));
        }
    }
    
    public Direction Vulcan_P(final Object[] array) {
        final long l = WrappedPacketInBlockPlace.b ^ (long)array[0] ^ 0x1E6ED3BB310AL;
        final int[] vulcan_T = Vulcan_T();
        boolean newerThan_v_1_8_8 = false;
        Label_0101: {
            Label_0098: {
                try {
                    newerThan_v_1_8_8 = WrappedPacketInBlockPlace.newerThan_v_1_8_8;
                    if (vulcan_T != null) {
                        break Label_0101;
                    }
                    if (!newerThan_v_1_8_8) {
                        break Label_0098;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                return new WrappedPacketInBlockPlace_1_9(new NMSPacket(this.packet.Vulcan_y(new Object[0]))).Vulcan_M(new Object[] { l });
            }
            final boolean newerThan_v_1_7_10 = WrappedPacketInBlockPlace.newerThan_v_1_7_10;
        }
        if (newerThan_v_1_8_8) {
            return Direction.Vulcan_O(new WrappedPacketInBlockPlace_1_8(new NMSPacket(this.packet.Vulcan_y(new Object[0]))).Vulcan_N(new Object[0]));
        }
        return Direction.Vulcan_O(new WrappedPacketInBlockPlace_1_7_10(new NMSPacket(this.packet.Vulcan_y(new Object[0]))).Vulcan_N(new Object[0]));
    }
    
    @Override
    public void Vulcan_c(final Object[] array) {
        final Direction direction = (Direction)array[0];
        final long l = WrappedPacketInBlockPlace.b ^ (long)array[1] ^ 0x61B862608C81L;
        final int[] vulcan_T = Vulcan_T();
        boolean newerThan_v_1_8_8 = false;
        Label_0133: {
            Label_0130: {
                try {
                    newerThan_v_1_8_8 = WrappedPacketInBlockPlace.newerThan_v_1_8_8;
                    if (vulcan_T != null) {
                        break Label_0133;
                    }
                    if (!newerThan_v_1_8_8) {
                        break Label_0130;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                new WrappedPacketInBlockPlace_1_9(new NMSPacket(this.packet.Vulcan_y(new Object[0]))).Vulcan_X(new Object[] { direction, l });
                if (vulcan_T == null) {
                    return;
                }
                int vulcan_K = AbstractCheck.Vulcan_K();
                AbstractCheck.Vulcan_y(++vulcan_K);
            }
            final boolean newerThan_v_1_7_10 = WrappedPacketInBlockPlace.newerThan_v_1_7_10;
        }
        if (newerThan_v_1_8_8) {
            new WrappedPacketInBlockPlace_1_8(new NMSPacket(this.packet.Vulcan_y(new Object[0]))).Vulcan_r(new Object[] { direction.Vulcan_d() });
            if (vulcan_T == null) {
                return;
            }
        }
        new WrappedPacketInBlockPlace_1_7_10(new NMSPacket(this.packet.Vulcan_y(new Object[0]))).Vulcan_V(new Object[] { direction.Vulcan_d() });
    }
    
    @Override
    public Vector3i Vulcan_c(final Object[] array) {
        final long n = WrappedPacketInBlockPlace.b ^ (long)array[0];
        final long l = n ^ 0x2D777C01BF6BL;
        final long i = n ^ 0x301FF7DE6283L;
        final int[] vulcan_T = Vulcan_T();
        boolean newerThan_v_1_8_8 = false;
        Label_0097: {
            try {
                newerThan_v_1_8_8 = WrappedPacketInBlockPlace.newerThan_v_1_8_8;
                if (vulcan_T != null) {
                    break Label_0097;
                }
                if (!newerThan_v_1_8_8) {
                    break Label_0097;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            final Vector3i vector3i = new WrappedPacketInBlockPlace_1_9(this.packet).Vulcan_U(new Object[] { l });
            try {
                if (vulcan_T == null) {
                    return vector3i;
                }
                final boolean newerThan_v_1_7_10 = WrappedPacketInBlockPlace.newerThan_v_1_7_10;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        if (newerThan_v_1_8_8) {
            final Vector3i vector3i = new WrappedPacketInBlockPlace_1_8(this.packet).Vulcan_t(new Object[] { i });
            if (vulcan_T == null) {
                return vector3i;
            }
        }
        return new WrappedPacketInBlockPlace_1_7_10(this.packet).Vulcan_o(new Object[0]);
    }
    
    public Optional Vulcan_r(final Object[] array) {
        final long n = WrappedPacketInBlockPlace.b ^ (long)array[0];
        final int[] vulcan_T = Vulcan_T();
        boolean b2 = false;
        Label_0052: {
            Label_0041: {
                boolean b;
                try {
                    b = (b2 = WrappedPacketInBlockPlace.newerThan_v_1_8_8);
                    if (vulcan_T != null) {
                        break Label_0052;
                    }
                    if (b) {
                        break Label_0041;
                    }
                    break Label_0041;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (b) {
                        return Optional.empty();
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            b2 = WrappedPacketInBlockPlace.newerThan_v_1_7_10;
        }
        if (b2) {
            return Optional.of(new WrappedPacketInBlockPlace_1_8(this.packet).Vulcan_O(new Object[0]));
        }
        return Optional.of(new WrappedPacketInBlockPlace_1_7_10(this.packet).Vulcan_u(new Object[0]));
    }
    
    public void Vulcan_P(final Object[] array) {
        final Vector3f vector3f = (Vector3f)array[0];
        final long n = WrappedPacketInBlockPlace.b ^ (long)array[1];
        final long l = n ^ 0x146D425B0756L;
        final int[] vulcan_T = Vulcan_T();
        boolean newerThan_v_1_8_8 = false;
        Label_0067: {
            Label_0064: {
                try {
                    newerThan_v_1_8_8 = WrappedPacketInBlockPlace.newerThan_v_1_8_8;
                    if (vulcan_T != null) {
                        break Label_0067;
                    }
                    if (!newerThan_v_1_8_8) {
                        break Label_0064;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                if (n >= 0L) {
                    return;
                }
            }
            final boolean newerThan_v_1_7_10 = WrappedPacketInBlockPlace.newerThan_v_1_7_10;
        }
        if (newerThan_v_1_8_8) {
            new WrappedPacketInBlockPlace_1_8(this.packet).Vulcan_p(new Object[] { l, vector3f });
            if (vulcan_T == null) {
                return;
            }
        }
        new WrappedPacketInBlockPlace_1_7_10(this.packet).Vulcan_C(new Object[] { vector3f });
    }
    
    public Optional Vulcan_I(final Object[] array) {
        final long n = WrappedPacketInBlockPlace.b ^ (long)array[0];
        final int[] vulcan_T = Vulcan_T();
        boolean b2 = false;
        Label_0052: {
            Label_0041: {
                boolean b;
                try {
                    b = (b2 = WrappedPacketInBlockPlace.newerThan_v_1_8_8);
                    if (vulcan_T != null) {
                        break Label_0052;
                    }
                    if (b) {
                        break Label_0041;
                    }
                    break Label_0041;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (b) {
                        return Optional.empty();
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            b2 = WrappedPacketInBlockPlace.newerThan_v_1_7_10;
        }
        if (b2) {
            return Optional.of(new WrappedPacketInBlockPlace_1_8(this.packet).Vulcan_O(new Object[0]));
        }
        return Optional.of(new WrappedPacketInBlockPlace_1_7_10(this.packet).Vulcan_z(new Object[0]));
    }
    
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final ItemStack itemStack = (ItemStack)array[1];
        final long n2;
        final long n = n2 = (WrappedPacketInBlockPlace.b ^ longValue);
        final long l = n2 ^ 0x4789132F5A6BL;
        final long i = n2 ^ 0x1B5C48D09528L;
        final int[] vulcan_T = Vulcan_T();
        boolean newerThan_v_1_8_8 = false;
        Label_0073: {
            Label_0070: {
                try {
                    newerThan_v_1_8_8 = WrappedPacketInBlockPlace.newerThan_v_1_8_8;
                    if (vulcan_T != null) {
                        break Label_0073;
                    }
                    if (!newerThan_v_1_8_8) {
                        break Label_0070;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                if (n > 0L) {
                    return;
                }
            }
            final boolean newerThan_v_1_7_10 = WrappedPacketInBlockPlace.newerThan_v_1_7_10;
        }
        if (newerThan_v_1_8_8) {
            new WrappedPacketInBlockPlace_1_8(this.packet).Vulcan_N(new Object[] { l, itemStack });
            if (vulcan_T == null) {
                return;
            }
        }
        new WrappedPacketInBlockPlace_1_7_10(this.packet).Vulcan_o(new Object[] { itemStack, i });
    }
    
    public static void Vulcan_z(final int[] vulcan_A) {
        WrappedPacketInBlockPlace.Vulcan_A = vulcan_A;
    }
    
    public static int[] Vulcan_T() {
        return WrappedPacketInBlockPlace.Vulcan_A;
    }
    
    static {
        b = Vulcan_a.a(-4684973343459518488L, -4393013146644902975L, MethodHandles.lookup().lookupClass()).a(42977558646627L);
        if (Vulcan_T() != null) {
            Vulcan_z(new int[1]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
