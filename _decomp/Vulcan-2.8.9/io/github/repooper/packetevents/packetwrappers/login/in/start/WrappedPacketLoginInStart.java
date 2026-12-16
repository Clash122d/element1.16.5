// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.login.in.start;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Login$Client;
import ac.vulcan.anticheat.Vulcan_Qh;
import java.util.UUID;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.gameprofile.WrappedGameProfile;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.utils.gameprofile.GameProfileUtil;
import java.util.Optional;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketLoginInStart extends WrappedPacket
{
    private static String[] Vulcan_u;
    private static final long b;
    
    public WrappedPacketLoginInStart(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public Optional Vulcan_U(final Object[] array) {
        final long n = WrappedPacketLoginInStart.b ^ (long)array[0] ^ 0x30997DB9F2C9L;
        final String[] vulcan_B = Vulcan_B();
        Label_0056: {
            ServerVersion serverVersion;
            try {
                final Object o;
                serverVersion = (ServerVersion)(o = WrappedPacketLoginInStart.version);
                if (vulcan_B != null) {
                    return Optional.of(GameProfileUtil.Vulcan_I(new Object[] { n, o }));
                }
                final ServerVersion serverVersion2 = ServerVersion.v_1_19;
                final boolean b = serverVersion.Vulcan_i(serverVersion2);
                if (b) {
                    break Label_0056;
                }
                break Label_0056;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final ServerVersion serverVersion2 = ServerVersion.v_1_19;
                final boolean b = serverVersion.Vulcan_i(serverVersion2);
                if (b) {
                    return Optional.empty();
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        Object o = this.readObject(0, NMSUtils.gameProfileClass);
        return Optional.of(GameProfileUtil.Vulcan_I(new Object[] { n, o }));
    }
    
    public void Vulcan_R(final Object[] array) {
        final WrappedGameProfile wrappedGameProfile = (WrappedGameProfile)array[0];
        final long n = WrappedPacketLoginInStart.b ^ (long)array[1];
        final long l = n ^ 0x486CDA6234A7L;
        final long i = n ^ 0x6B98FC80E112L;
        final String[] vulcan_B = Vulcan_B();
        Object o = null;
        Label_0154: {
            Label_0108: {
                Label_0070: {
                    ServerVersion serverVersion;
                    try {
                        serverVersion = (ServerVersion)(o = WrappedPacketLoginInStart.version);
                        if (vulcan_B != null) {
                            break Label_0154;
                        }
                        final ServerVersion serverVersion2 = ServerVersion.v_1_19;
                        final boolean b = serverVersion.Vulcan_i(serverVersion2);
                        if (b) {
                            break Label_0070;
                        }
                        break Label_0108;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final ServerVersion serverVersion2 = ServerVersion.v_1_19;
                        final boolean b = serverVersion.Vulcan_i(serverVersion2);
                        if (!b) {
                            break Label_0108;
                        }
                        this.writeString(0, wrappedGameProfile.Vulcan_s(new Object[0]));
                        if (vulcan_B == null) {
                            return;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                int vulcan_K = AbstractCheck.Vulcan_K();
                AbstractCheck.Vulcan_y(++vulcan_K);
            }
            o = GameProfileUtil.Vulcan_U(new Object[] { l, wrappedGameProfile.Vulcan_b(new Object[0]), wrappedGameProfile.Vulcan_s(new Object[0]) });
        }
        this.Vulcan_u(new Object[] { NMSUtils.gameProfileClass, i, 0, o });
    }
    
    public String Vulcan_f(final Object[] array) {
        final long n = WrappedPacketLoginInStart.b ^ (long)array[0] ^ 0x3F4F8F8E3780L;
        final String[] vulcan_B = Vulcan_B();
        Label_0056: {
            ServerVersion serverVersion;
            try {
                final Object o;
                serverVersion = (ServerVersion)(o = WrappedPacketLoginInStart.version);
                if (vulcan_B != null) {
                    return GameProfileUtil.Vulcan_I(new Object[] { n, o }).Vulcan_s(new Object[0]);
                }
                final ServerVersion serverVersion2 = ServerVersion.v_1_19;
                final boolean b = serverVersion.Vulcan_i(serverVersion2);
                if (b) {
                    break Label_0056;
                }
                break Label_0056;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final ServerVersion serverVersion2 = ServerVersion.v_1_19;
                final boolean b = serverVersion.Vulcan_i(serverVersion2);
                if (b) {
                    return this.readString(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        Object o = this.readObject(0, NMSUtils.gameProfileClass);
        return GameProfileUtil.Vulcan_I(new Object[] { n, o }).Vulcan_s(new Object[0]);
    }
    
    public void Vulcan_q(final Object[] array) {
        final String s = (String)array[0];
        final long n = WrappedPacketLoginInStart.b ^ (long)array[1];
        final String[] vulcan_B = Vulcan_B();
        Label_0072: {
            Label_0054: {
                try {
                    if (vulcan_B != null) {
                        break Label_0072;
                    }
                    final ServerVersion serverVersion = WrappedPacketLoginInStart.version;
                    final ServerVersion serverVersion2 = ServerVersion.v_1_19;
                    final boolean b = serverVersion.Vulcan_i(serverVersion2);
                    if (b) {
                        break Label_0054;
                    }
                    break Label_0072;
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                try {
                    final ServerVersion serverVersion = WrappedPacketLoginInStart.version;
                    final ServerVersion serverVersion2 = ServerVersion.v_1_19;
                    final boolean b = serverVersion.Vulcan_i(serverVersion2);
                    if (!b) {
                        break Label_0072;
                    }
                    this.writeString(0, s);
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_B != null) {
                    throw new IllegalAccessException("Please use the setGameProfile method in the WrappedPacketLoginInStart wrapper to change the username!");
                }
            }
            catch (final IllegalAccessException ex3) {
                throw a(ex3);
            }
        }
    }
    
    @Vulcan_Qh
    public UUID Vulcan_s(final Object[] array) {
        final long n = WrappedPacketLoginInStart.b ^ (long)array[0] ^ 0x71446963B3L;
        final String[] vulcan_B = Vulcan_B();
        Label_0056: {
            ServerVersion serverVersion;
            try {
                final Object o;
                serverVersion = (ServerVersion)(o = WrappedPacketLoginInStart.version);
                if (vulcan_B != null) {
                    return GameProfileUtil.Vulcan_I(new Object[] { n, o }).Vulcan_b(new Object[0]);
                }
                final ServerVersion serverVersion2 = ServerVersion.v_1_19_1;
                final boolean b = serverVersion.Vulcan_i(serverVersion2);
                if (b) {
                    break Label_0056;
                }
                break Label_0056;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final ServerVersion serverVersion2 = ServerVersion.v_1_19_1;
                final boolean b = serverVersion.Vulcan_i(serverVersion2);
                if (b) {
                    return (UUID)this.readObject(0, UUID.class);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        Object o = this.readObject(0, NMSUtils.gameProfileClass);
        return GameProfileUtil.Vulcan_I(new Object[] { n, o }).Vulcan_b(new Object[0]);
    }
    
    public void Vulcan_C(final Object[] array) {
        final long longValue = (long)array[0];
        final UUID uuid = (UUID)array[1];
        final long n = WrappedPacketLoginInStart.b ^ longValue;
        final String[] vulcan_B = Vulcan_B();
        Label_0078: {
            Label_0054: {
                try {
                    if (vulcan_B != null) {
                        break Label_0078;
                    }
                    final ServerVersion serverVersion = WrappedPacketLoginInStart.version;
                    final ServerVersion serverVersion2 = ServerVersion.v_1_19_1;
                    final boolean b = serverVersion.Vulcan_i(serverVersion2);
                    if (b) {
                        break Label_0054;
                    }
                    break Label_0078;
                }
                catch (final IllegalAccessException ex) {
                    throw a(ex);
                }
                try {
                    final ServerVersion serverVersion = WrappedPacketLoginInStart.version;
                    final ServerVersion serverVersion2 = ServerVersion.v_1_19_1;
                    final boolean b = serverVersion.Vulcan_i(serverVersion2);
                    if (!b) {
                        break Label_0078;
                    }
                    this.writeObject(0, uuid);
                }
                catch (final IllegalAccessException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (n > 0L && vulcan_B != null) {
                    throw new IllegalAccessException("Please use the setGameProfile method in the WrappedPacketLoginInStart wrapper to change the uuid!");
                }
            }
            catch (final IllegalAccessException ex3) {
                throw a(ex3);
            }
        }
        try {
            final int vulcan_U = AbstractCheck.Vulcan_U();
            if (n < 0L || vulcan_U == 0) {
                Vulcan_x(new String[vulcan_U]);
            }
        }
        catch (final IllegalAccessException ex4) {
            throw a(ex4);
        }
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            if (PacketTypeClasses$Login$Client.START != null) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    public static void Vulcan_x(final String[] vulcan_u) {
        WrappedPacketLoginInStart.Vulcan_u = vulcan_u;
    }
    
    public static String[] Vulcan_B() {
        return WrappedPacketLoginInStart.Vulcan_u;
    }
    
    static {
        b = Vulcan_a.a(-4507093051704328246L, -5953745231778469209L, MethodHandles.lookup().lookupClass()).a(139891465504055L);
        if (Vulcan_B() != null) {
            Vulcan_x(new String[5]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
