// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.kickdisconnect;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketOutKickDisconnect extends WrappedPacket implements SendableWrapper
{
    private static Constructor kickDisconnectConstructor;
    private String kickMessage;
    private static String Vulcan_s;
    private static final long b;
    
    public WrappedPacketOutKickDisconnect(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutKickDisconnect(final String kickMessage) {
        this.kickMessage = kickMessage;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            WrappedPacketOutKickDisconnect.kickDisconnectConstructor = PacketTypeClasses$Play$Server.KICK_DISCONNECT.getConstructor(NMSUtils.iChatBaseComponentClass);
        }
        catch (final NoSuchMethodException ex) {
            ex.printStackTrace();
        }
    }
    
    public String Vulcan_H(final Object[] array) {
        final long l = WrappedPacketOutKickDisconnect.b ^ (long)array[0] ^ 0x65735C6DCDC0L;
        final String vulcan_P = Vulcan_P();
        Label_0087: {
            try {
                final WrappedPacketOutKickDisconnect wrappedPacketOutKickDisconnect = this;
                if (vulcan_P == null) {
                    return wrappedPacketOutKickDisconnect.kickMessage;
                }
                if (this.packet == null) {
                    break Label_0087;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return NMSUtils.Vulcan_J(new Object[] { l, this.readObject(0, NMSUtils.iChatBaseComponentClass) });
        }
        final WrappedPacketOutKickDisconnect wrappedPacketOutKickDisconnect = this;
        return wrappedPacketOutKickDisconnect.kickMessage;
    }
    
    public void Vulcan_f(final Object[] array) {
        final String kickMessage = (String)array[0];
        final long n2;
        final long n = n2 = (WrappedPacketOutKickDisconnect.b ^ (long)array[1]);
        final long l = n2 ^ 0x2DDEF5B7714AL;
        final long i = n2 ^ 0x4F6E7D56EBF7L;
        final String vulcan_P = Vulcan_P();
        Label_0157: {
            WrappedPacketOutKickDisconnect wrappedPacketOutKickDisconnect = null;
            Label_0145: {
                try {
                    wrappedPacketOutKickDisconnect = this;
                    if (vulcan_P == null) {
                        break Label_0145;
                    }
                    if (this.packet == null) {
                        break Label_0145;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                final Object vulcan_W = NMSUtils.Vulcan_W(new Object[] { kickMessage, i });
                try {
                    this.Vulcan_u(new Object[] { NMSUtils.iChatBaseComponentClass, l, 0, vulcan_W });
                    if (n <= 0L || vulcan_P != null) {
                        break Label_0157;
                    }
                    wrappedPacketOutKickDisconnect = this;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            wrappedPacketOutKickDisconnect.kickMessage = kickMessage;
            try {
                if (n >= 0L) {
                    if (AbstractCheck.Vulcan_K() != 0) {
                        Vulcan_W("YrMkjc");
                    }
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutKickDisconnect.b ^ 0x38C0E4CE53CCL;
        final long l = n ^ 0x639C11218A24L;
        final long i = n ^ 0xDD252E5BE5BL;
        final long j = n ^ 0x5868953940CL;
        final String vulcan_P = Vulcan_P();
        final Object instance = WrappedPacketOutKickDisconnect.kickDisconnectConstructor.newInstance(NMSUtils.Vulcan_W(new Object[] { NMSUtils.Vulcan_Q(new Object[] { this.Vulcan_H(new Object[] { i }), l }), j }));
        if (vulcan_P == null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return instance;
    }
    
    public static void Vulcan_W(final String vulcan_s) {
        WrappedPacketOutKickDisconnect.Vulcan_s = vulcan_s;
    }
    
    public static String Vulcan_P() {
        return WrappedPacketOutKickDisconnect.Vulcan_s;
    }
    
    static {
        b = Vulcan_a.a(-1288855454675377543L, 8525813146328160240L, MethodHandles.lookup().lookupClass()).a(66673558617388L);
        if (Vulcan_P() == null) {
            Vulcan_W("vuWwAb");
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
