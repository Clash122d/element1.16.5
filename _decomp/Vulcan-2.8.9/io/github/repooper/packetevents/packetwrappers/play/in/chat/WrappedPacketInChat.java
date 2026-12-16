// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.chat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import io.github.repooper.packetevents.utils.SaltSignature;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.time.Instant;
import java.util.Optional;
import io.github.repooper.packetevents.utils.reflection.SubclassUtil;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketInChat extends WrappedPacket
{
    private static Class VANILLA_SALT_SIGNATURE_CLASS;
    private static Constructor VANILLA_SALT_SIGNATURE_CONSTRUCTOR;
    private static int[] Vulcan_m;
    private static final long b;
    
    public WrappedPacketInChat(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final long l = longValue ^ 0x99BE6547CF3L;
        final int[] vulcan_a = Vulcan_a();
        if (WrappedPacketInChat.version.Vulcan_i(ServerVersion.v_1_19)) {
            final Class vulcan_K = Reflection.Vulcan_K(new Object[] { "net.minecraft.util.MinecraftEncryption" });
            Label_0115: {
                Class clazz;
                try {
                    if (longValue < 0L) {
                        break Label_0115;
                    }
                    clazz = vulcan_K;
                    if (vulcan_a == null) {
                        break Label_0115;
                    }
                    if (clazz == null) {
                        return;
                    }
                }
                catch (final NoSuchMethodException ex) {
                    throw a(ex);
                }
                WrappedPacketInChat.VANILLA_SALT_SIGNATURE_CLASS = SubclassUtil.Vulcan_J(new Object[] { l, vulcan_K, "b" });
                try {
                    final Class vanilla_SALT_SIGNATURE_CLASS = WrappedPacketInChat.VANILLA_SALT_SIGNATURE_CLASS;
                    WrappedPacketInChat.VANILLA_SALT_SIGNATURE_CONSTRUCTOR = clazz.getConstructor(Long.TYPE, byte[].class);
                }
                catch (final NoSuchMethodException ex2) {
                    ex2.printStackTrace();
                }
            }
        }
    }
    
    public String Vulcan_f(final Object[] array) {
        return this.readString(0);
    }
    
    public void Vulcan_H(final Object[] array) {
        this.writeString(0, (String)array[0]);
    }
    
    public Optional Vulcan_o(final Object[] array) {
        final long n = WrappedPacketInChat.b ^ (long)array[0];
        final int[] vulcan_a = Vulcan_a();
        Optional<Object> optional = null;
        Label_0070: {
            Label_0067: {
                Object value = null;
                Label_0047: {
                    ServerVersion serverVersion;
                    try {
                        serverVersion = (ServerVersion)(value = WrappedPacketInChat.version);
                        if (vulcan_a == null) {
                            break Label_0047;
                        }
                        final ServerVersion serverVersion2 = ServerVersion.v_1_19;
                        final boolean b = serverVersion.Vulcan_i(serverVersion2);
                        if (b) {
                            break Label_0047;
                        }
                        break Label_0067;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final ServerVersion serverVersion2 = ServerVersion.v_1_19;
                        final boolean b = serverVersion.Vulcan_i(serverVersion2);
                        if (!b) {
                            break Label_0067;
                        }
                        value = this.readObject(0, Instant.class);
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                optional = Optional.of(value);
                break Label_0070;
            }
            optional = Optional.empty();
        }
        if (vulcan_a == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return optional;
    }
    
    public void Vulcan_b(final Object[] array) {
        final long longValue = (long)array[0];
        final Instant instant = (Instant)array[1];
        final long n = WrappedPacketInChat.b ^ longValue;
        try {
            if (WrappedPacketInChat.version.Vulcan_i(ServerVersion.v_1_19)) {
                this.writeObject(0, instant);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public Optional Vulcan_u(final Object[] array) {
        final long n = WrappedPacketInChat.b ^ (long)array[0];
        final int[] vulcan_a = Vulcan_a();
        Object o = null;
        Label_0047: {
            ServerVersion serverVersion;
            try {
                serverVersion = (ServerVersion)(o = WrappedPacketInChat.version);
                if (vulcan_a == null) {
                    break Label_0047;
                }
                final ServerVersion serverVersion2 = ServerVersion.v_1_19;
                final boolean b = serverVersion.Vulcan_i(serverVersion2);
                if (b) {
                    break Label_0047;
                }
                return Optional.empty();
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final ServerVersion serverVersion2 = ServerVersion.v_1_19;
                final boolean b = serverVersion.Vulcan_i(serverVersion2);
                if (!b) {
                    return Optional.empty();
                }
                o = this.readObject(0, WrappedPacketInChat.VANILLA_SALT_SIGNATURE_CLASS);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacket wrappedPacket = new WrappedPacket(new NMSPacket(o));
        return Optional.of(new SaltSignature(wrappedPacket.readLong(0), wrappedPacket.readByteArray(0)));
    }
    
    public void Vulcan_q(final Object[] array) {
        final long longValue = (long)array[0];
        final SaltSignature saltSignature = (SaltSignature)array[1];
        final long l = WrappedPacketInChat.b ^ longValue ^ 0x42793671000L;
        if (WrappedPacketInChat.version.Vulcan_i(ServerVersion.v_1_19)) {
            Object instance = null;
            try {
                instance = WrappedPacketInChat.VANILLA_SALT_SIGNATURE_CONSTRUCTOR.newInstance(saltSignature.Vulcan_J(new Object[0]), saltSignature.Vulcan_e(new Object[0]));
            }
            catch (final InstantiationException | IllegalAccessException | InvocationTargetException ex) {
                ((Throwable)ex).printStackTrace();
            }
            this.Vulcan_u(new Object[] { WrappedPacketInChat.VANILLA_SALT_SIGNATURE_CLASS, l, 0, instance });
        }
    }
    
    public boolean Vulcan_f(final Object[] array) {
        final long n = WrappedPacketInChat.b ^ (long)array[0];
        final int[] vulcan_a = Vulcan_a();
        Label_0047: {
            boolean b;
            try {
                final boolean vulcan_i;
                b = (vulcan_i = WrappedPacketInChat.version.Vulcan_i(ServerVersion.v_1_19));
                if (vulcan_a == null) {
                    return vulcan_i;
                }
                if (b) {
                    break Label_0047;
                }
                return false;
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
        return false;
    }
    
    public void Vulcan_k(final Object[] array) {
        final long longValue = (long)array[0];
        final boolean booleanValue = (boolean)array[1];
        final long n = WrappedPacketInChat.b ^ longValue;
        try {
            if (WrappedPacketInChat.version.Vulcan_i(ServerVersion.v_1_19)) {
                this.writeBoolean(0, booleanValue);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public static void Vulcan_l(final int[] vulcan_m) {
        WrappedPacketInChat.Vulcan_m = vulcan_m;
    }
    
    public static int[] Vulcan_a() {
        return WrappedPacketInChat.Vulcan_m;
    }
    
    static {
        b = Vulcan_a.a(-233351591911546388L, -7927916706635757494L, MethodHandles.lookup().lookupClass()).a(130792595670043L);
        if (Vulcan_a() == null) {
            Vulcan_l(new int[3]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
