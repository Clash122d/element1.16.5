// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.handshaking.setprotocol;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketHandshakingInSetProtocol extends WrappedPacket
{
    private static boolean between_V_1_17_And_1_20_1;
    private static AbstractCheck[] Vulcan_E;
    private static final long b;
    
    public WrappedPacketHandshakingInSetProtocol(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final AbstractCheck[] vulcan_v = Vulcan_v();
        boolean vulcan_i = false;
        Label_0083: {
            Label_0082: {
                Label_0079: {
                    Label_0063: {
                        boolean vulcan_S = false;
                        AbstractCheck[] array2 = null;
                        Label_0047: {
                            boolean b;
                            try {
                                b = (vulcan_S = (vulcan_i = WrappedPacketHandshakingInSetProtocol.version.Vulcan_i(ServerVersion.v_1_17)));
                                array2 = vulcan_v;
                                if (longValue < 0L) {
                                    break Label_0063;
                                }
                                if (array2 != null) {
                                    break Label_0063;
                                }
                                if (b) {
                                    break Label_0047;
                                }
                                break Label_0082;
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            try {
                                if (!b) {
                                    break Label_0082;
                                }
                                vulcan_i = (vulcan_S = WrappedPacketHandshakingInSetProtocol.version.Vulcan_S(ServerVersion.v_1_20_2));
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            if (array2 != null) {
                                break Label_0079;
                            }
                            if (!vulcan_S) {
                                break Label_0082;
                            }
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    vulcan_i = true;
                }
                break Label_0083;
            }
            vulcan_i = false;
        }
        WrappedPacketHandshakingInSetProtocol.between_V_1_17_And_1_20_1 = vulcan_i;
    }
    
    public int Vulcan_E(final Object[] array) {
        final long n = WrappedPacketHandshakingInSetProtocol.b ^ (long)array[0];
        final AbstractCheck[] vulcan_v = Vulcan_v();
        int between_V_1_17_And_1_20_1 = 0;
        Label_0046: {
            try {
                between_V_1_17_And_1_20_1 = (WrappedPacketHandshakingInSetProtocol.between_V_1_17_And_1_20_1 ? 1 : 0);
                if (vulcan_v != null) {
                    return this.readInt(between_V_1_17_And_1_20_1);
                }
                if (between_V_1_17_And_1_20_1 == 0) {
                    break Label_0046;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return this.readInt(between_V_1_17_And_1_20_1);
        }
        return this.readInt(between_V_1_17_And_1_20_1);
    }
    
    public void Vulcan_j(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = WrappedPacketHandshakingInSetProtocol.b ^ (long)array[1];
        final AbstractCheck[] vulcan_v = Vulcan_v();
        Label_0057: {
            int between_V_1_17_And_1_20_1 = 0;
            Label_0056: {
                Label_0053: {
                    try {
                        between_V_1_17_And_1_20_1 = (WrappedPacketHandshakingInSetProtocol.between_V_1_17_And_1_20_1 ? 1 : 0);
                        if (vulcan_v != null) {
                            break Label_0053;
                        }
                        if (between_V_1_17_And_1_20_1 == 0) {
                            break Label_0056;
                        }
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                }
                break Label_0057;
            }
            try {
                this.writeInt(between_V_1_17_And_1_20_1, intValue);
                final int vulcan_K = AbstractCheck.Vulcan_K();
                if (n < 0L || vulcan_K != 0) {
                    Vulcan_G(new AbstractCheck[vulcan_K]);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
    }
    
    public int Vulcan_s(final Object[] array) {
        final long n = WrappedPacketHandshakingInSetProtocol.b ^ (long)array[0];
        final AbstractCheck[] vulcan_v = Vulcan_v();
        int between_V_1_17_And_1_20_1 = 0;
        Label_0046: {
            try {
                between_V_1_17_And_1_20_1 = (WrappedPacketHandshakingInSetProtocol.between_V_1_17_And_1_20_1 ? 1 : 0);
                if (vulcan_v != null) {
                    return this.readInt(between_V_1_17_And_1_20_1);
                }
                if (between_V_1_17_And_1_20_1 == 0) {
                    break Label_0046;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return this.readInt(between_V_1_17_And_1_20_1);
        }
        return this.readInt(between_V_1_17_And_1_20_1);
    }
    
    public void Vulcan_G(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = WrappedPacketHandshakingInSetProtocol.b ^ (long)array[1];
        final AbstractCheck[] vulcan_v = Vulcan_v();
        int between_V_1_17_And_1_20_1 = 0;
        Label_0057: {
            Label_0054: {
                try {
                    between_V_1_17_And_1_20_1 = (WrappedPacketHandshakingInSetProtocol.between_V_1_17_And_1_20_1 ? 1 : 0);
                    if (vulcan_v != null) {
                        break Label_0054;
                    }
                    if (between_V_1_17_And_1_20_1 == 0) {
                        break Label_0057;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
            }
            break Label_0057;
        }
        this.writeInt(between_V_1_17_And_1_20_1, intValue);
        if (vulcan_v != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public String Vulcan_x(final Object[] array) {
        return this.readString(0);
    }
    
    public void Vulcan_i(final Object[] array) {
        this.writeString(0, (String)array[0]);
    }
    
    public static void Vulcan_G(final AbstractCheck[] vulcan_E) {
        WrappedPacketHandshakingInSetProtocol.Vulcan_E = vulcan_E;
    }
    
    public static AbstractCheck[] Vulcan_v() {
        return WrappedPacketHandshakingInSetProtocol.Vulcan_E;
    }
    
    static {
        b = Vulcan_a.a(-683364733840435195L, 3601040157944091734L, MethodHandles.lookup().lookupClass()).a(141198482021516L);
        if (Vulcan_v() != null) {
            Vulcan_G(new AbstractCheck[5]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
