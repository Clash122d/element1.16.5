// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.blockdig;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import io.github.repooper.packetevents.utils.player.Direction;
import io.github.repooper.packetevents.utils.vector.Vector3i;
import io.github.repooper.packetevents.utils.reflection.SubclassUtil;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Client;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketInBlockDig extends WrappedPacket
{
    private static Class digTypeClass;
    private static boolean isVersionLowerThan_v_1_8;
    private static int Vulcan_H;
    private static final long b;
    
    public WrappedPacketInBlockDig(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0xD3684CF7602L;
        final long i = longValue ^ 0x447D978C5FA4L;
        final int vulcan_A = Vulcan_A();
        final Class block_DIG = PacketTypeClasses$Play$Client.BLOCK_DIG;
        WrappedPacketInBlockDig.isVersionLowerThan_v_1_8 = WrappedPacketInBlockDig.version.Vulcan_S(ServerVersion.v_1_8);
        final int n = vulcan_A;
        Label_0088: {
            try {
                if (n != 0) {
                    break Label_0088;
                }
                if (WrappedPacketInBlockDig.version == ServerVersion.v_1_7_10) {
                    return;
                }
            }
            catch (final ClassNotFoundException ex) {
                throw a(ex);
            }
            try {
                WrappedPacketInBlockDig.digTypeClass = NMSUtils.Vulcan_N(new Object[] { "EnumPlayerDigType" });
            }
            catch (final ClassNotFoundException ex2) {
                Class digTypeClass = null;
                Label_0146: {
                    Class clazz;
                    try {
                        WrappedPacketInBlockDig.digTypeClass = SubclassUtil.Vulcan_e(new Object[] { l, block_DIG, "EnumPlayerDigType" });
                        clazz = (digTypeClass = WrappedPacketInBlockDig.digTypeClass);
                        if (n != 0) {
                            break Label_0146;
                        }
                        if (clazz == null) {
                            break Label_0146;
                        }
                        return;
                    }
                    catch (final ClassNotFoundException ex3) {
                        throw a(ex3);
                    }
                    try {
                        if (clazz != null) {
                            return;
                        }
                        digTypeClass = SubclassUtil.Vulcan_i(new Object[] { i, block_DIG, 0 });
                    }
                    catch (final ClassNotFoundException ex4) {
                        throw a(ex4);
                    }
                }
                WrappedPacketInBlockDig.digTypeClass = digTypeClass;
            }
        }
    }
    
    public Vector3i Vulcan_P(final Object[] array) {
        final long n = WrappedPacketInBlockDig.b ^ (long)array[0] ^ 0x193EB6D09C15L;
        final int vulcan_A = Vulcan_A();
        int n2 = 0;
        Label_0050: {
            boolean b;
            try {
                b = ((n2 = (WrappedPacketInBlockDig.isVersionLowerThan_v_1_8 ? 1 : 0)) != 0);
                if (vulcan_A != 0) {
                    return new Vector3i(n2, this.readInt(1), this.readInt(2));
                }
                if (b) {
                    break Label_0050;
                }
                return this.Vulcan_Q(new Object[] { n, 0 });
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (!b) {
                    return this.Vulcan_Q(new Object[] { n, 0 });
                }
                n2 = this.readInt(0);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return new Vector3i(n2, this.readInt(1), this.readInt(2));
    }
    
    public void Vulcan_y(final Object[] array) {
        final long longValue = (long)array[0];
        final Vector3i vector3i = (Vector3i)array[1];
        final long n = WrappedPacketInBlockDig.b ^ longValue;
        final long l = n ^ 0x728BFF5AC3CCL;
        final int vulcan_c = Vulcan_c();
        Label_0102: {
            Label_0057: {
                try {
                    if (vulcan_c == 0) {
                        break Label_0102;
                    }
                    final boolean b = WrappedPacketInBlockDig.isVersionLowerThan_v_1_8;
                    if (b) {
                        break Label_0057;
                    }
                    break Label_0102;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b = WrappedPacketInBlockDig.isVersionLowerThan_v_1_8;
                    if (!b) {
                        break Label_0102;
                    }
                    this.writeInt(0, vector3i.x);
                    this.writeInt(1, vector3i.y);
                    this.writeInt(2, vector3i.z);
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (n > 0L) {
                    if (vulcan_c == 0) {
                        this.Vulcan_I(new Object[] { l, 0, vector3i });
                    }
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    public Direction Vulcan_O(final Object[] array) {
        final long n = WrappedPacketInBlockDig.b ^ (long)array[0];
        final int vulcan_A = Vulcan_A();
        int n3 = 0;
        Label_0041: {
            int n2;
            try {
                n2 = (n3 = (WrappedPacketInBlockDig.isVersionLowerThan_v_1_8 ? 1 : 0));
                if (vulcan_A != 0) {
                    return Direction.Vulcan_O(n3);
                }
                if (n2 != 0) {
                    break Label_0041;
                }
                return Direction.values()[this.readEnumConstant(0, NMSUtils.enumDirectionClass).ordinal()];
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (n2 == 0) {
                    return Direction.values()[this.readEnumConstant(0, NMSUtils.enumDirectionClass).ordinal()];
                }
                n3 = this.readInt(3);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return Direction.Vulcan_O(n3);
    }
    
    public void Vulcan_f(final Object[] array) {
        final long longValue = (long)array[0];
        final Direction direction = (Direction)array[1];
        final long n = WrappedPacketInBlockDig.b ^ longValue;
        final long l = n ^ 0x2D990A98EF2AL;
        int vulcan_A = Vulcan_A();
        Label_0156: {
            final int n2;
            Label_0084: {
                Label_0057: {
                    try {
                        if (vulcan_A != 0) {
                            break Label_0057;
                        }
                        final boolean b = WrappedPacketInBlockDig.isVersionLowerThan_v_1_8;
                        if (b) {
                            break Label_0057;
                        }
                        break Label_0084;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = WrappedPacketInBlockDig.isVersionLowerThan_v_1_8;
                        if (!b) {
                            break Label_0084;
                        }
                        this.writeInt(3, direction.Vulcan_d());
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                final int n3;
                n2 = (n3 = vulcan_A);
                if (n < 0L) {
                    break Label_0156;
                }
                if (n2 == 0) {
                    break Label_0156;
                }
            }
            this.Vulcan_u(new Object[] { NMSUtils.enumDirectionClass, l, 0, EnumUtil.Vulcan_d(new Object[] { NMSUtils.enumDirectionClass, direction.ordinal() }) });
            try {
                final int vulcan_K = AbstractCheck.Vulcan_K();
                if (n >= 0L) {
                    if (n2 == 0) {
                        return;
                    }
                    ++vulcan_A;
                }
                Vulcan_W(vulcan_K);
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    public WrappedPacketInBlockDig$PlayerDigType Vulcan_h(final Object[] array) {
        final long n = WrappedPacketInBlockDig.b ^ (long)array[0];
        try {
            if (WrappedPacketInBlockDig.isVersionLowerThan_v_1_8) {
                return WrappedPacketInBlockDig$PlayerDigType.values()[this.readInt(4)];
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return WrappedPacketInBlockDig$PlayerDigType.values()[this.readEnumConstant(0, WrappedPacketInBlockDig.digTypeClass).ordinal()];
    }
    
    public void Vulcan_l(final Object[] array) {
        final long longValue = (long)array[0];
        final WrappedPacketInBlockDig$PlayerDigType wrappedPacketInBlockDig$PlayerDigType = (WrappedPacketInBlockDig$PlayerDigType)array[1];
        final long n = WrappedPacketInBlockDig.b ^ longValue;
        final int vulcan_A = Vulcan_A();
        Label_0088: {
            Label_0048: {
                try {
                    if (vulcan_A != 0) {
                        break Label_0048;
                    }
                    final boolean b = WrappedPacketInBlockDig.isVersionLowerThan_v_1_8;
                    if (b) {
                        break Label_0048;
                    }
                    break Label_0088;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b = WrappedPacketInBlockDig.isVersionLowerThan_v_1_8;
                    if (!b) {
                        break Label_0088;
                    }
                    this.writeInt(4, wrappedPacketInBlockDig$PlayerDigType.ordinal());
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            final int n2 = vulcan_A;
            if (n > 0L) {
                if (n2 == 0) {
                    return;
                }
                AbstractCheck.Vulcan_K();
            }
            int n3 = n2;
            AbstractCheck.Vulcan_y(++n3);
        }
        this.writeEnumConstant(0, EnumUtil.Vulcan_d(new Object[] { WrappedPacketInBlockDig.digTypeClass, wrappedPacketInBlockDig$PlayerDigType.ordinal() }));
    }
    
    public static void Vulcan_W(final int vulcan_H) {
        WrappedPacketInBlockDig.Vulcan_H = vulcan_H;
    }
    
    public static int Vulcan_A() {
        return WrappedPacketInBlockDig.Vulcan_H;
    }
    
    public static int Vulcan_c() {
        final int vulcan_A = Vulcan_A();
        try {
            if (vulcan_A == 0) {
                return 2;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        b = Vulcan_a.a(-800597157212590969L, -7109069749333431432L, MethodHandles.lookup().lookupClass()).a(188035918158157L);
        if (Vulcan_c() == 0) {
            Vulcan_W(124);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
