// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.login.out.success;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Login$Server;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.gameprofile.GameProfileUtil;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.utils.gameprofile.WrappedGameProfile;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketLoginOutSuccess extends WrappedPacket
{
    private WrappedGameProfile wrappedGameProfile;
    private static int Vulcan_P;
    private static final long b;
    
    public WrappedPacketLoginOutSuccess(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedGameProfile Vulcan_S(final Object[] array) {
        final long l = ((long)array[0] << 16 | (long)(int)array[1] << 48 >>> 48) ^ WrappedPacketLoginOutSuccess.b ^ 0x7349370A24B7L;
        final int vulcan_d = Vulcan_d();
        Label_0077: {
            try {
                final WrappedPacketLoginOutSuccess wrappedPacketLoginOutSuccess = this;
                if (vulcan_d == 0) {
                    return wrappedPacketLoginOutSuccess.wrappedGameProfile;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0077;
                }
                break Label_0077;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return GameProfileUtil.Vulcan_I(new Object[] { l, this.readObject(0, NMSUtils.gameProfileClass) });
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketLoginOutSuccess wrappedPacketLoginOutSuccess = this;
        return wrappedPacketLoginOutSuccess.wrappedGameProfile;
    }
    
    public void Vulcan_C(final Object[] array) {
        final WrappedGameProfile wrappedGameProfile = (WrappedGameProfile)array[0];
        final long n2;
        final long n = n2 = (WrappedPacketLoginOutSuccess.b ^ (long)array[1]);
        final long l = n2 ^ 0xFCB7515A307L;
        final long i = n2 ^ 0x2C3F53F776B2L;
        final int vulcan_M = Vulcan_M();
        WrappedPacketLoginOutSuccess wrappedPacketLoginOutSuccess = null;
        Label_0181: {
            Label_0180: {
                try {
                    wrappedPacketLoginOutSuccess = this;
                    if (vulcan_M != 0) {
                        break Label_0181;
                    }
                    if (this.packet == null) {
                        break Label_0180;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                this.Vulcan_u(new Object[] { NMSUtils.gameProfileClass, i, 0, GameProfileUtil.Vulcan_U(new Object[] { l, wrappedGameProfile.Vulcan_b(new Object[0]), wrappedGameProfile.Vulcan_s(new Object[0]) }) });
                final int n3 = vulcan_M;
                if (n >= 0L) {
                    if (n3 == 0) {
                        return;
                    }
                    AbstractCheck.Vulcan_K();
                }
                int n4 = n3;
                AbstractCheck.Vulcan_y(++n4);
            }
            wrappedPacketLoginOutSuccess = this;
        }
        wrappedPacketLoginOutSuccess.wrappedGameProfile = wrappedGameProfile;
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            if (PacketTypeClasses$Login$Server.SUCCESS != null) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    public static void Vulcan_W(final int vulcan_P) {
        WrappedPacketLoginOutSuccess.Vulcan_P = vulcan_P;
    }
    
    public static int Vulcan_d() {
        return WrappedPacketLoginOutSuccess.Vulcan_P;
    }
    
    public static int Vulcan_M() {
        final int vulcan_d = Vulcan_d();
        try {
            if (vulcan_d == 0) {
                return 51;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        b = Vulcan_a.a(2923172279436246727L, 4621299358590072366L, MethodHandles.lookup().lookupClass()).a(149713179724207L);
        if (Vulcan_d() == 0) {
            Vulcan_W(110);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
