// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.updatesign;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.vector.Vector3i;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Client;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInUpdateSign extends WrappedPacket
{
    private static boolean v_1_7_mode;
    private static boolean strArrayMode;
    private static int Vulcan_G;
    private static final long b;
    
    public WrappedPacketInUpdateSign(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final long n = longValue ^ 0x57B7DBB2245DL;
        final int vulcan_W = Vulcan_W();
        boolean strArrayMode = false;
        Label_0144: {
            Label_0081: {
                try {
                    if (Reflection.Vulcan_Y(new Object[] { PacketTypeClasses$Play$Client.UPDATE_SIGN, Integer.TYPE, 0, n }) != null) {
                        final boolean v_1_7_mode;
                        strArrayMode = (v_1_7_mode = true);
                        break Label_0081;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                boolean v_1_7_mode;
                strArrayMode = (v_1_7_mode = false);
                try {
                    if (longValue >= 0L) {
                        WrappedPacketInUpdateSign.v_1_7_mode = v_1_7_mode;
                        if (Reflection.Vulcan_Y(new Object[] { PacketTypeClasses$Play$Client.UPDATE_SIGN, String[].class, 0, n }) == null) {
                            break Label_0081;
                        }
                        strArrayMode = true;
                    }
                    break Label_0144;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            strArrayMode = false;
        }
        WrappedPacketInUpdateSign.strArrayMode = strArrayMode;
        final int n2 = vulcan_W;
        if (longValue > 0L) {
            if (n2 != 0) {
                return;
            }
            AbstractCheck.Vulcan_U();
        }
        int n3 = n2;
        AbstractCheck.Vulcan_y(++n3);
    }
    
    public Vector3i Vulcan_b(final Object[] array) {
        final long n = WrappedPacketInUpdateSign.b ^ (long)array[0] ^ 0x72053884C225L;
        final int vulcan_W = Vulcan_W();
        int n2 = 0;
        Label_0050: {
            boolean b;
            try {
                b = ((n2 = (WrappedPacketInUpdateSign.v_1_7_mode ? 1 : 0)) != 0);
                if (vulcan_W == 0) {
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
    
    public void Vulcan_K(final Object[] array) {
        final Vector3i vector3i = (Vector3i)array[0];
        final long n = WrappedPacketInUpdateSign.b ^ (long)array[1];
        final long l = n ^ 0x4A928B6F0B69L;
        final int vulcan_T = Vulcan_T();
        Label_0106: {
            Label_0058: {
                try {
                    if (vulcan_T != 0) {
                        break Label_0106;
                    }
                    final boolean b = WrappedPacketInUpdateSign.v_1_7_mode;
                    if (b) {
                        break Label_0058;
                    }
                    break Label_0106;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b = WrappedPacketInUpdateSign.v_1_7_mode;
                    if (!b) {
                        break Label_0106;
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
                if (n >= 0L) {
                    if (vulcan_T != 0) {
                        this.Vulcan_I(new Object[] { l, 0, vector3i });
                    }
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    public String[] Vulcan_b(final Object[] array) {
        final long l = WrappedPacketInUpdateSign.b ^ (long)array[0] ^ 0x72E8F2BE2A6AL;
        try {
            if (WrappedPacketInUpdateSign.strArrayMode) {
                return this.readStringArray(0);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return NMSUtils.Vulcan_N(new Object[] { l, (Object[])this.readAnyObject(1) });
    }
    
    public void Vulcan_V(final Object[] array) {
        final long longValue = (long)array[0];
        final String[] array2 = (String[])array[1];
        final long n = WrappedPacketInUpdateSign.b ^ longValue;
        final long l = n ^ 0x62088493A4D1L;
        int vulcan_W = Vulcan_W();
        Label_0114: {
            final int n2;
            Label_0081: {
                Label_0057: {
                    try {
                        if (vulcan_W == 0) {
                            break Label_0057;
                        }
                        final boolean b = WrappedPacketInUpdateSign.strArrayMode;
                        if (b) {
                            break Label_0057;
                        }
                        break Label_0081;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = WrappedPacketInUpdateSign.strArrayMode;
                        if (!b) {
                            break Label_0081;
                        }
                        this.writeStringArray(0, array2);
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                final int n3;
                n2 = (n3 = vulcan_W);
                if (n <= 0L) {
                    break Label_0114;
                }
                if (n2 != 0) {
                    break Label_0114;
                }
            }
            this.writeAnyObject(1, NMSUtils.Vulcan_V(new Object[] { l, array2 }));
            try {
                final int vulcan_U = AbstractCheck.Vulcan_U();
                if (n >= 0L) {
                    if (n2 != 0) {
                        return;
                    }
                    ++vulcan_W;
                }
                Vulcan_F(vulcan_U);
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    public boolean Vulcan_p(final Object[] array) {
        final long n = WrappedPacketInUpdateSign.b ^ (long)array[0];
        final int vulcan_W = Vulcan_W();
        Label_0047: {
            boolean b;
            try {
                final boolean vulcan_i;
                b = (vulcan_i = WrappedPacketInUpdateSign.version.Vulcan_i(ServerVersion.v_1_20));
                if (vulcan_W == 0) {
                    return vulcan_i;
                }
                if (b) {
                    break Label_0047;
                }
                return true;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (b) {
                    return this.readBoolean(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return true;
    }
    
    public void Vulcan_p(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean booleanValue = (boolean)array[1];
        final long n = WrappedPacketInUpdateSign.b ^ longValue;
        try {
            if (WrappedPacketInUpdateSign.version.Vulcan_i(ServerVersion.v_1_20)) {
                this.writeBoolean(0, booleanValue);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public static void Vulcan_F(final int vulcan_G) {
        WrappedPacketInUpdateSign.Vulcan_G = vulcan_G;
    }
    
    public static int Vulcan_W() {
        return WrappedPacketInUpdateSign.Vulcan_G;
    }
    
    public static int Vulcan_T() {
        final int vulcan_W = Vulcan_W();
        try {
            if (vulcan_W == 0) {
                return 78;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        b = Vulcan_a.a(-2497760490554984393L, 131086776005166200L, MethodHandles.lookup().lookupClass()).a(155383332348140L);
        if (Vulcan_W() == 0) {
            Vulcan_F(123);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
