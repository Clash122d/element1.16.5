// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.login.in.custompayload;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.PacketEvents;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketLoginInCustomPayload extends WrappedPacket
{
    private static boolean v_1_17;
    private static String[] Vulcan_r;
    private static final long b;
    
    public WrappedPacketLoginInCustomPayload(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        WrappedPacketLoginInCustomPayload.v_1_17 = WrappedPacketLoginInCustomPayload.version.Vulcan_i(ServerVersion.v_1_17);
    }
    
    public int Vulcan_G(final Object[] array) {
        final long n = WrappedPacketLoginInCustomPayload.b ^ (long)array[0];
        final String[] vulcan_r = Vulcan_r();
        int v_1_17 = 0;
        Label_0046: {
            try {
                v_1_17 = (WrappedPacketLoginInCustomPayload.v_1_17 ? 1 : 0);
                if (vulcan_r != null) {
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
    
    public void Vulcan_y(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = WrappedPacketLoginInCustomPayload.b ^ (long)array[1];
        final String[] vulcan_r = Vulcan_r();
        int v_1_17 = 0;
        Label_0057: {
            Label_0054: {
                try {
                    v_1_17 = (WrappedPacketLoginInCustomPayload.v_1_17 ? 1 : 0);
                    if (vulcan_r != null) {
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
        if (vulcan_r != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    public byte[] Vulcan_V(final Object[] array) {
        return PacketEvents.Vulcan_g().Vulcan_v().Vulcan_s(new Object[] { this.Vulcan_R(new Object[0]), WrappedPacketLoginInCustomPayload.b ^ (long)array[0] ^ 0x36252455A12DL });
    }
    
    public void Vulcan_R(final Object[] array) {
        final long longValue = (long)array[0];
        final byte[] array2 = (byte[])array[1];
        final long l = WrappedPacketLoginInCustomPayload.b ^ longValue ^ 0x5F50A14566F7L;
        Vulcan_r();
        PacketEvents.Vulcan_g().Vulcan_v().Vulcan_B(new Object[] { this.Vulcan_R(new Object[0]), array2, l });
        try {
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_P(new String[5]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    private Object Vulcan_R(final Object[] array) {
        return new WrappedPacket(new NMSPacket(this.readObject(0, NMSUtils.packetDataSerializerClass))).readObject(0, NMSUtils.byteBufClass);
    }
    
    public void Vulcan_v(final Object[] array) {
        PacketEvents.Vulcan_g().Vulcan_v().Vulcan_K(new Object[] { this.Vulcan_R(new Object[0]) });
    }
    
    public void Vulcan_s(final Object[] array) {
        PacketEvents.Vulcan_g().Vulcan_v().Vulcan_w(new Object[] { this.Vulcan_R(new Object[0]) });
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketLoginInCustomPayload.version.Vulcan_E(ServerVersion.v_1_12_2);
    }
    
    public static void Vulcan_P(final String[] vulcan_r) {
        WrappedPacketLoginInCustomPayload.Vulcan_r = vulcan_r;
    }
    
    public static String[] Vulcan_r() {
        return WrappedPacketLoginInCustomPayload.Vulcan_r;
    }
    
    static {
        b = Vulcan_a.a(-1022888843799012722L, -7463010927592272725L, MethodHandles.lookup().lookupClass()).a(178453584370882L);
        if (Vulcan_r() != null) {
            Vulcan_P(new String[5]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
