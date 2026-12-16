// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.windowclick;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import org.bukkit.inventory.ItemStack;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInWindowClick extends WrappedPacket
{
    private static boolean legacy;
    private static boolean v_1_17;
    private static Class invClickTypeClass;
    private static String[] Vulcan_o;
    private static final long b;
    
    public WrappedPacketInWindowClick(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        WrappedPacketInWindowClick.legacy = WrappedPacketInWindowClick.version.Vulcan_D(ServerVersion.v_1_8_8);
        final String[] vulcan_i = Vulcan_i();
        WrappedPacketInWindowClick.v_1_17 = WrappedPacketInWindowClick.version.Vulcan_i(ServerVersion.v_1_17);
        final String[] array2 = vulcan_i;
        Label_0100: {
            Class invClickTypeClass = null;
            Label_0076: {
                Class clazz;
                try {
                    WrappedPacketInWindowClick.invClickTypeClass = NMSUtils.Vulcan_G(new Object[] { "InventoryClickType" });
                    clazz = (invClickTypeClass = WrappedPacketInWindowClick.invClickTypeClass);
                    if (array2 != null) {
                        break Label_0076;
                    }
                    if (clazz == null) {
                        break Label_0076;
                    }
                    break Label_0100;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (clazz != null) {
                        break Label_0100;
                    }
                    invClickTypeClass = NMSUtils.Vulcan_F(new Object[] { "world.inventory.InventoryClickType" });
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            WrappedPacketInWindowClick.invClickTypeClass = invClickTypeClass;
        }
        if (array2 != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public int Vulcan_r(final Object[] array) {
        final long n = WrappedPacketInWindowClick.b ^ (long)array[0];
        final String[] vulcan_i = Vulcan_i();
        int v_1_17 = 0;
        Label_0046: {
            try {
                v_1_17 = (WrappedPacketInWindowClick.v_1_17 ? 1 : 0);
                if (vulcan_i != null) {
                    return this.readInt(v_1_17);
                }
                if (v_1_17 == 0) {
                    break Label_0046;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return this.readInt(v_1_17);
        }
        return this.readInt(v_1_17);
    }
    
    public void Vulcan_j(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = WrappedPacketInWindowClick.b ^ longValue;
        final String[] vulcan_i = Vulcan_i();
        int v_1_17 = 0;
        Label_0057: {
            Label_0054: {
                try {
                    v_1_17 = (WrappedPacketInWindowClick.v_1_17 ? 1 : 0);
                    if (vulcan_i != null) {
                        break Label_0054;
                    }
                    if (v_1_17 == 0) {
                        break Label_0057;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
            }
            break Label_0057;
        }
        this.writeInt(v_1_17, intValue);
    }
    
    public int Vulcan_u(final Object[] array) {
        final long n = WrappedPacketInWindowClick.b ^ (long)array[0];
        final String[] vulcan_i = Vulcan_i();
        int v_1_17 = 0;
        Label_0046: {
            try {
                v_1_17 = (WrappedPacketInWindowClick.v_1_17 ? 1 : 0);
                if (vulcan_i != null) {
                    return this.readInt(v_1_17);
                }
                if (v_1_17 == 0) {
                    break Label_0046;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return this.readInt(v_1_17);
        }
        return this.readInt(v_1_17);
    }
    
    public void Vulcan__(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = WrappedPacketInWindowClick.b ^ (long)array[1];
        final String[] vulcan_i = Vulcan_i();
        int v_1_17 = 0;
        Label_0057: {
            Label_0054: {
                try {
                    v_1_17 = (WrappedPacketInWindowClick.v_1_17 ? 1 : 0);
                    if (vulcan_i != null) {
                        break Label_0054;
                    }
                    if (v_1_17 == 0) {
                        break Label_0057;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
            }
            break Label_0057;
        }
        this.writeInt(v_1_17, intValue);
    }
    
    public int Vulcan_S(final Object[] array) {
        final long n = WrappedPacketInWindowClick.b ^ (long)array[0];
        final String[] vulcan_i = Vulcan_i();
        int v_1_17 = 0;
        Label_0046: {
            try {
                v_1_17 = (WrappedPacketInWindowClick.v_1_17 ? 1 : 0);
                if (vulcan_i != null) {
                    return this.readInt(v_1_17);
                }
                if (v_1_17 == 0) {
                    break Label_0046;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return this.readInt(v_1_17);
        }
        return this.readInt(v_1_17);
    }
    
    public void Vulcan_q(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = WrappedPacketInWindowClick.b ^ longValue;
        final String[] vulcan_i = Vulcan_i();
        int v_1_17 = 0;
        Label_0057: {
            Label_0054: {
                try {
                    v_1_17 = (WrappedPacketInWindowClick.v_1_17 ? 1 : 0);
                    if (vulcan_i != null) {
                        break Label_0054;
                    }
                    if (v_1_17 == 0) {
                        break Label_0057;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
            }
            break Label_0057;
        }
        this.writeInt(v_1_17, intValue);
    }
    
    public int Vulcan_l(final Object[] array) {
        final long n = WrappedPacketInWindowClick.b ^ (long)array[0];
        final String[] vulcan_i = Vulcan_i();
        Label_0041: {
            boolean b;
            try {
                final short n2;
                b = ((n2 = (short)(WrappedPacketInWindowClick.v_1_17 ? 1 : 0)) != 0);
                if (vulcan_i != null) {
                    return n2;
                }
                if (b) {
                    break Label_0041;
                }
                return this.readShort(0);
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (b) {
                    return this.readInt(2);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return this.readShort(0);
    }
    
    public void Vulcan_G(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = WrappedPacketInWindowClick.b ^ (long)array[1];
        final String[] vulcan_i = Vulcan_i();
        Label_0077: {
            Label_0052: {
                try {
                    if (vulcan_i != null) {
                        break Label_0077;
                    }
                    final boolean b = WrappedPacketInWindowClick.v_1_17;
                    if (b) {
                        break Label_0052;
                    }
                    break Label_0077;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b = WrappedPacketInWindowClick.v_1_17;
                    if (!b) {
                        break Label_0077;
                    }
                    this.writeInt(2, intValue);
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (n > 0L) {
                    if (vulcan_i != null) {
                        this.writeShort(0, (short)intValue);
                    }
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    public int Vulcan_M(final Object[] array) {
        final long n = WrappedPacketInWindowClick.b ^ (long)array[0];
        final String[] vulcan_i = Vulcan_i();
        int n2 = 0;
        Label_0041: {
            boolean b;
            try {
                b = ((n2 = (WrappedPacketInWindowClick.legacy ? 1 : 0)) != 0);
                if (vulcan_i != null) {
                    return n2;
                }
                if (b) {
                    break Label_0041;
                }
                return this.readEnumConstant(0, WrappedPacketInWindowClick.invClickTypeClass).ordinal();
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (!b) {
                    return this.readEnumConstant(0, WrappedPacketInWindowClick.invClickTypeClass).ordinal();
                }
                n2 = this.readInt(3);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return n2;
    }
    
    public void Vulcan_T(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = WrappedPacketInWindowClick.b ^ (long)array[1];
        final String[] vulcan_i = Vulcan_i();
        Label_0111: {
            final Object[] array4;
            Label_0099: {
                Label_0077: {
                    Label_0052: {
                        try {
                            if (vulcan_i != null) {
                                break Label_0052;
                            }
                            final boolean b = WrappedPacketInWindowClick.legacy;
                            if (b) {
                                break Label_0052;
                            }
                            break Label_0077;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            final boolean b = WrappedPacketInWindowClick.legacy;
                            if (!b) {
                                break Label_0077;
                            }
                            this.writeInt(3, intValue);
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    final String[] array3;
                    final String[] array2 = array3 = vulcan_i;
                    if (n < 0L) {
                        break Label_0099;
                    }
                    if (array2 == null) {
                        break Label_0111;
                    }
                }
                array4 = new Object[] { WrappedPacketInWindowClick.invClickTypeClass, intValue };
            }
            this.writeEnumConstant(0, EnumUtil.Vulcan_d(array4));
            try {
                final int vulcan_U = AbstractCheck.Vulcan_U();
                if (n <= 0L || vulcan_U == 0) {
                    Vulcan_s(new String[vulcan_U]);
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    public ItemStack Vulcan_f(final Object[] array) {
        return this.Vulcan_R(new Object[] { 0 });
    }
    
    public void Vulcan_N(final Object[] array) {
        this.Vulcan_O(new Object[] { 0, array[0], WrappedPacketInWindowClick.b ^ (long)array[1] ^ 0x344B5914AF48L });
    }
    
    public static void Vulcan_s(final String[] vulcan_o) {
        WrappedPacketInWindowClick.Vulcan_o = vulcan_o;
    }
    
    public static String[] Vulcan_i() {
        return WrappedPacketInWindowClick.Vulcan_o;
    }
    
    static {
        b = Vulcan_a.a(8316907812034336600L, 5250037393432054644L, MethodHandles.lookup().lookupClass()).a(211506562461451L);
        if (Vulcan_i() != null) {
            Vulcan_s(new String[3]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
