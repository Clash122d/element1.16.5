// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.login.out.encryptionbegin;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Login$Server;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.security.KeyFactory;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.security.PublicKey;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketLoginOutEncryptionBegin extends WrappedPacket
{
    private static boolean v_1_17;
    private static int[] Vulcan_x;
    private static final long b;
    
    public WrappedPacketLoginOutEncryptionBegin(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        WrappedPacketLoginOutEncryptionBegin.v_1_17 = WrappedPacketLoginOutEncryptionBegin.version.Vulcan_i(ServerVersion.v_1_17);
    }
    
    public String Vulcan_R(final Object[] array) {
        return this.readString(0);
    }
    
    public void Vulcan_T(final Object[] array) {
        this.writeString(0, (String)array[0]);
    }
    
    public PublicKey Vulcan_N(final Object[] array) {
        final long n = WrappedPacketLoginOutEncryptionBegin.b ^ (long)array[0];
        Vulcan_H();
        PublicKey vulcan_M = null;
        Label_0064: {
            try {
                if (WrappedPacketLoginOutEncryptionBegin.v_1_17) {
                    vulcan_M = this.Vulcan_M(new Object[] { this.readByteArray(0) });
                    break Label_0064;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            vulcan_M = (PublicKey)this.readObject(0, PublicKey.class);
            try {
                final int vulcan_K = AbstractCheck.Vulcan_K();
                if (n < 0L || vulcan_K != 0) {
                    Vulcan_o(new int[vulcan_K]);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return vulcan_M;
    }
    
    public void Vulcan_U(final Object[] array) {
        final long longValue = (long)array[0];
        final PublicKey publicKey = (PublicKey)array[1];
        final long n = WrappedPacketLoginOutEncryptionBegin.b ^ longValue;
        final int[] vulcan_H = Vulcan_H();
        Label_0077: {
            Label_0048: {
                try {
                    if (vulcan_H != null) {
                        break Label_0077;
                    }
                    final boolean b = WrappedPacketLoginOutEncryptionBegin.v_1_17;
                    if (b) {
                        break Label_0048;
                    }
                    break Label_0077;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b = WrappedPacketLoginOutEncryptionBegin.v_1_17;
                    if (!b) {
                        break Label_0077;
                    }
                    this.writeByteArray(0, publicKey.getEncoded());
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (n > 0L) {
                    if (vulcan_H != null) {
                        this.writeObject(0, publicKey);
                    }
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
    }
    
    public byte[] Vulcan_y(final Object[] array) {
        final long n = WrappedPacketLoginOutEncryptionBegin.b ^ (long)array[0];
        final int[] vulcan_H = Vulcan_H();
        int v_1_17 = 0;
        Label_0046: {
            try {
                v_1_17 = (WrappedPacketLoginOutEncryptionBegin.v_1_17 ? 1 : 0);
                if (vulcan_H != null) {
                    return this.readByteArray(v_1_17);
                }
                if (v_1_17 == 0) {
                    break Label_0046;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            return this.readByteArray(v_1_17);
        }
        return this.readByteArray(v_1_17);
    }
    
    public void Vulcan_P(final Object[] array) {
        final byte[] array2 = (byte[])array[0];
        final long n = WrappedPacketLoginOutEncryptionBegin.b ^ (long)array[1];
        final int[] vulcan_H = Vulcan_H();
        int v_1_17 = 0;
        Label_0054: {
            Label_0051: {
                try {
                    v_1_17 = (WrappedPacketLoginOutEncryptionBegin.v_1_17 ? 1 : 0);
                    if (vulcan_H != null) {
                        break Label_0051;
                    }
                    if (v_1_17 == 0) {
                        break Label_0054;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
            }
            break Label_0054;
        }
        this.writeByteArray(v_1_17, array2);
        if (vulcan_H != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    private PublicKey Vulcan_M(final Object[] array) {
        final byte[] encodedKey = (byte[])array[0];
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(encodedKey));
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            if (PacketTypeClasses$Login$Server.ENCRYPTION_BEGIN != null) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    public static void Vulcan_o(final int[] vulcan_x) {
        WrappedPacketLoginOutEncryptionBegin.Vulcan_x = vulcan_x;
    }
    
    public static int[] Vulcan_H() {
        return WrappedPacketLoginOutEncryptionBegin.Vulcan_x;
    }
    
    static {
        b = Vulcan_a.a(5919590580774559258L, 1084525189272675508L, MethodHandles.lookup().lookupClass()).a(105352706892343L);
        if (Vulcan_H() != null) {
            Vulcan_o(new int[3]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
