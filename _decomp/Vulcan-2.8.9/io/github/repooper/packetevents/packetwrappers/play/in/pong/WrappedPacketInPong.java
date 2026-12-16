// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.pong;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInPong extends WrappedPacket
{
    private int id;
    private static AbstractCheck[] Vulcan_d;
    private static final long b;
    
    public WrappedPacketInPong(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketInPong(final int id) {
        final long n = WrappedPacketInPong.b ^ 0x63AA8CF0BC6BL;
        Vulcan_V();
        this.id = id;
        try {
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_x(new AbstractCheck[4]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public int Vulcan__(final Object[] array) {
        final long n = WrappedPacketInPong.b ^ (long)array[0];
        final AbstractCheck[] vulcan_V = Vulcan_V();
        Label_0042: {
            try {
                final WrappedPacketInPong wrappedPacketInPong = this;
                if (vulcan_V != null) {
                    return wrappedPacketInPong.id;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readInt(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketInPong wrappedPacketInPong = this;
        return wrappedPacketInPong.id;
    }
    
    public void Vulcan_T(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = WrappedPacketInPong.b ^ longValue;
        final AbstractCheck[] vulcan_V = Vulcan_V();
        WrappedPacketInPong wrappedPacketInPong = null;
        Label_0086: {
            Label_0085: {
                Label_0053: {
                    try {
                        wrappedPacketInPong = this;
                        if (vulcan_V != null) {
                            break Label_0086;
                        }
                        final NMSPacket nmsPacket = this.packet;
                        if (nmsPacket != null) {
                            break Label_0053;
                        }
                        break Label_0085;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final NMSPacket nmsPacket = this.packet;
                        if (nmsPacket == null) {
                            break Label_0085;
                        }
                        this.writeInt(0, intValue);
                        if (vulcan_V == null) {
                            return;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                int vulcan_U = AbstractCheck.Vulcan_U();
                AbstractCheck.Vulcan_y(++vulcan_U);
            }
            wrappedPacketInPong = this;
        }
        wrappedPacketInPong.id = intValue;
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketInPong.version.Vulcan_i(ServerVersion.v_1_17);
    }
    
    public static void Vulcan_x(final AbstractCheck[] vulcan_d) {
        WrappedPacketInPong.Vulcan_d = vulcan_d;
    }
    
    public static AbstractCheck[] Vulcan_V() {
        return WrappedPacketInPong.Vulcan_d;
    }
    
    static {
        b = Vulcan_a.a(9133235023568601934L, 8596921792364386099L, MethodHandles.lookup().lookupClass()).a(182175839058753L);
        if (Vulcan_V() != null) {
            Vulcan_x(new AbstractCheck[4]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
