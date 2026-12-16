// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import java.lang.invoke.MethodHandles;
import org.bukkit.entity.Entity;

public class Vulcan__u extends Vulcan__4
{
    public static final Vulcan__u Vulcan_v;
    private static final int Vulcan_G;
    private static final int Vulcan_H;
    private static final int Vulcan_z;
    private static final int Vulcan_k;
    private static final int Vulcan_R;
    private static final long Vulcan_E;
    private static final long Vulcan_B;
    private static final long Vulcan_D;
    private static final String Vulcan_C;
    private static final String[] b;
    
    public Vulcan__u(final int n, final int n2, final int n3) {
        super(n, n2, n3);
    }
    
    public Vulcan__u(final double n, final double n2, final double n3) {
        super(n, n2, n3);
    }
    
    public Vulcan__u(final Entity entity) {
        this(entity.getLocation().getX(), entity.getLocation().getY(), entity.getLocation().getZ());
    }
    
    public Vulcan__u(final Vulcan__7 vulcan__7) {
        this(vulcan__7.Vulcan_N, vulcan__7.Vulcan_h, vulcan__7.Vulcan_L);
    }
    
    public Vulcan__u(final Vulcan__4 vulcan__4) {
        this(vulcan__4.Vulcan_O(new Object[0]), vulcan__4.Vulcan_A(new Object[0]), vulcan__4.Vulcan_m(new Object[0]));
    }
    
    public Vulcan__u Vulcan_m(final Object[] array) {
        return new Vulcan__u(this.Vulcan_O(new Object[0]) + (double)array[0], this.Vulcan_A(new Object[0]) + (double)array[1], this.Vulcan_m(new Object[0]) + (double)array[2]);
    }
    
    public Vulcan__u Vulcan_h(final Object[] array) {
        return new Vulcan__u(this.Vulcan_O(new Object[0]) + (int)array[0], this.Vulcan_A(new Object[0]) + (int)array[1], this.Vulcan_m(new Object[0]) + (int)array[2]);
    }
    
    public Vulcan__u Vulcan_D(final Object[] array) {
        final Vulcan__4 vulcan__4 = (Vulcan__4)array[0];
        return new Vulcan__u(this.Vulcan_O(new Object[0]) + vulcan__4.Vulcan_O(new Object[0]), this.Vulcan_A(new Object[0]) + vulcan__4.Vulcan_A(new Object[0]), this.Vulcan_m(new Object[0]) + vulcan__4.Vulcan_m(new Object[0]));
    }
    
    public Vulcan__u Vulcan_S(final Object[] array) {
        final Vulcan__4 vulcan__4 = (Vulcan__4)array[0];
        return new Vulcan__u(this.Vulcan_O(new Object[0]) - vulcan__4.Vulcan_O(new Object[0]), this.Vulcan_A(new Object[0]) - vulcan__4.Vulcan_A(new Object[0]), this.Vulcan_m(new Object[0]) - vulcan__4.Vulcan_m(new Object[0]));
    }
    
    public Vulcan__u Vulcan_i(final Object[] array) {
        final int intValue = (int)array[0];
        return new Vulcan__u(this.Vulcan_O(new Object[0]) * intValue, this.Vulcan_A(new Object[0]) * intValue, this.Vulcan_m(new Object[0]) * intValue);
    }
    
    public Vulcan__u Vulcan_e(final Object[] array) {
        return this.Vulcan_C(new Object[] { 1 });
    }
    
    public static String spigot() {
        return Vulcan__u.b[1];
    }
    
    public static String nonce() {
        return Vulcan__u.b[3];
    }
    
    public static String resource() {
        return Vulcan__u.b[2];
    }
    
    public Vulcan__u Vulcan_C(final Object[] array) {
        return this.Vulcan_G(new Object[] { Vulcan_L.UP, (int)array[0] });
    }
    
    public Vulcan__u Vulcan_d(final Object[] array) {
        return this.Vulcan_y(new Object[] { 1 });
    }
    
    public Vulcan__u Vulcan_y(final Object[] array) {
        return this.Vulcan_G(new Object[] { Vulcan_L.DOWN, (int)array[0] });
    }
    
    public Vulcan__u Vulcan_Q(final Object[] array) {
        return this.Vulcan_a(new Object[] { 1 });
    }
    
    public Vulcan__u Vulcan_a(final Object[] array) {
        return this.Vulcan_G(new Object[] { Vulcan_L.NORTH, (int)array[0] });
    }
    
    @Override
    public Vulcan__u Vulcan_j(final Object[] array) {
        return this.Vulcan_U(new Object[] { 1 });
    }
    
    public Vulcan__u Vulcan_U(final Object[] array) {
        return this.Vulcan_G(new Object[] { Vulcan_L.SOUTH, (int)array[0] });
    }
    
    public Vulcan__u Vulcan_c(final Object[] array) {
        return this.Vulcan_I(new Object[] { 1 });
    }
    
    public Vulcan__u Vulcan_I(final Object[] array) {
        return this.Vulcan_G(new Object[] { Vulcan_L.WEST, (int)array[0] });
    }
    
    public Vulcan__u Vulcan_r(final Object[] array) {
        return this.Vulcan_Z(new Object[] { 1 });
    }
    
    public Vulcan__u Vulcan_Z(final Object[] array) {
        return this.Vulcan_G(new Object[] { Vulcan_L.EAST, (int)array[0] });
    }
    
    public Vulcan__u Vulcan_E(final Object[] array) {
        return this.Vulcan_G(new Object[] { array[0], 1 });
    }
    
    public Vulcan__u Vulcan_G(final Object[] array) {
        final Vulcan_L vulcan_L = (Vulcan_L)array[0];
        final int intValue = (int)array[1];
        return new Vulcan__u(this.Vulcan_O(new Object[0]) + vulcan_L.Vulcan_A() * intValue, this.Vulcan_A(new Object[0]) + vulcan_L.Vulcan_k() * intValue, this.Vulcan_m(new Object[0]) + vulcan_L.Vulcan_e() * intValue);
    }
    
    public Vulcan__u Vulcan_J(final Object[] array) {
        final Vulcan__4 vulcan__4 = (Vulcan__4)array[0];
        return new Vulcan__u(this.Vulcan_A(new Object[0]) * vulcan__4.Vulcan_m(new Object[0]) - this.Vulcan_m(new Object[0]) * vulcan__4.Vulcan_A(new Object[0]), this.Vulcan_m(new Object[0]) * vulcan__4.Vulcan_O(new Object[0]) - this.Vulcan_O(new Object[0]) * vulcan__4.Vulcan_m(new Object[0]), this.Vulcan_O(new Object[0]) * vulcan__4.Vulcan_A(new Object[0]) - this.Vulcan_A(new Object[0]) * vulcan__4.Vulcan_O(new Object[0]));
    }
    
    public long Vulcan_M(final Object[] array) {
        return ((long)this.Vulcan_O(new Object[0]) & Vulcan__u.Vulcan_E) << Vulcan__u.Vulcan_R | ((long)this.Vulcan_A(new Object[0]) & Vulcan__u.Vulcan_B) << Vulcan__u.Vulcan_k | ((long)this.Vulcan_m(new Object[0]) & Vulcan__u.Vulcan_D) << 0;
    }
    
    public static Vulcan__u Vulcan_M(final Object[] array) {
        final long longValue = (long)array[0];
        return new Vulcan__u((int)(longValue << 64 - Vulcan__u.Vulcan_R - Vulcan__u.Vulcan_G >> 64 - Vulcan__u.Vulcan_G), (int)(longValue << 64 - Vulcan__u.Vulcan_k - Vulcan__u.Vulcan_z >> 64 - Vulcan__u.Vulcan_z), (int)(longValue << 64 - Vulcan__u.Vulcan_H >> 64 - Vulcan__u.Vulcan_H));
    }
    
    public static Iterable Vulcan_S(final Object[] array) {
        final Vulcan__u vulcan__u = (Vulcan__u)array[0];
        final Vulcan__u vulcan__u2 = (Vulcan__u)array[1];
        return new Vulcan_eU(new Vulcan__u(Math.min(vulcan__u.Vulcan_O(new Object[0]), vulcan__u2.Vulcan_O(new Object[0])), Math.min(vulcan__u.Vulcan_A(new Object[0]), vulcan__u2.Vulcan_A(new Object[0])), Math.min(vulcan__u.Vulcan_m(new Object[0]), vulcan__u2.Vulcan_m(new Object[0]))), new Vulcan__u(Math.max(vulcan__u.Vulcan_O(new Object[0]), vulcan__u2.Vulcan_O(new Object[0])), Math.max(vulcan__u.Vulcan_A(new Object[0]), vulcan__u2.Vulcan_A(new Object[0])), Math.max(vulcan__u.Vulcan_m(new Object[0]), vulcan__u2.Vulcan_m(new Object[0]))));
    }
    
    public static Iterable Vulcan_K(final Object[] array) {
        final Vulcan__u vulcan__u = (Vulcan__u)array[0];
        final Vulcan__u vulcan__u2 = (Vulcan__u)array[1];
        return new Vulcan_Qt(new Vulcan__u(Math.min(vulcan__u.Vulcan_O(new Object[0]), vulcan__u2.Vulcan_O(new Object[0])), Math.min(vulcan__u.Vulcan_A(new Object[0]), vulcan__u2.Vulcan_A(new Object[0])), Math.min(vulcan__u.Vulcan_m(new Object[0]), vulcan__u2.Vulcan_m(new Object[0]))), new Vulcan__u(Math.max(vulcan__u.Vulcan_O(new Object[0]), vulcan__u2.Vulcan_O(new Object[0])), Math.max(vulcan__u.Vulcan_A(new Object[0]), vulcan__u2.Vulcan_A(new Object[0])), Math.max(vulcan__u.Vulcan_m(new Object[0]), vulcan__u2.Vulcan_m(new Object[0]))));
    }
    
    @Override
    public Vulcan__4 Vulcan_j(final Object[] array) {
        return this.Vulcan_J(new Object[] { array[0] });
    }
    
    static {
        final long n = Vulcan_a.a(1186188912483126458L, -6584236467564152344L, MethodHandles.lookup().lookupClass()).a(217680129694784L) ^ 0x683A37082C32L;
        final long l = n ^ 0x5E6BF97CED65L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[4];
        int n2 = 0;
        String s;
        int n3 = (s = "´\u00fd\u00fa\u009e\u00dd+T\u00fcy\b\u000bm\u00f4\u0013&\u00c7\u0010º\u00d8\u0091#\u00f7\u00c8µ\rQº7i\u00f8l³\u0084").length();
        int n4 = 16;
        int n5 = -1;
    Label_0145:
        while (true) {
            while (true) {
                ++n5;
                final String s2 = s;
                final int beginIndex = n5;
                String s3 = s2.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = a(instance.doFinal(s3.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                continue Label_0145;
                            }
                            n3 = (s = "|\u008b\u0091\u0000\u00d3\u0002\u00e3U\u00d5\u00e0gs¹?¢\u00ce\u00fc\u00fa¦\f \u00ee\u001d\u001f\u0010\u00c9C\u0087\u00dchº\u00f8\u001aS\u001f\u00fd\u00f9\u00e3+\u0090\u00ed").length();
                            n4 = 24;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0145;
                        }
                    }
                    ++n5;
                    final String s4 = s;
                    final int beginIndex2 = n5;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n4);
                    n6 = 0;
                }
            }
            break;
        }
        b = b2;
        Vulcan_C = Vulcan__u.b[0];
        Vulcan_v = new Vulcan__u(0, 0, 0);
        Vulcan_G = 1 + Vulcan_ej.Vulcan_j(new Object[] { Vulcan_ej.Vulcan_z(new Object[] { 30000000 }), l });
        Vulcan_H = Vulcan__u.Vulcan_G;
        Vulcan_z = 64 - Vulcan__u.Vulcan_G - Vulcan__u.Vulcan_H;
        Vulcan_k = 0 + Vulcan__u.Vulcan_H;
        Vulcan_R = Vulcan__u.Vulcan_k + Vulcan__u.Vulcan_z;
        Vulcan_E = (1L << Vulcan__u.Vulcan_G) - 1L;
        Vulcan_B = (1L << Vulcan__u.Vulcan_z) - 1L;
        Vulcan_D = (1L << Vulcan__u.Vulcan_H) - 1L;
    }
    
    private static String a(final byte[] array) {
        int count = 0;
        final int length;
        final char[] value = new char[length = array.length];
        for (int i = 0; i < length; ++i) {
            final int n;
            if ((n = (0xFF & array[i])) < 192) {
                value[count++] = (char)n;
            }
            else if (n < 224) {
                value[count++] = (char)((char)((char)(n & 0x1F) << 6) | (char)(array[++i] & 0x3F));
            }
            else if (i < length - 2) {
                value[count++] = (char)((char)((char)((char)(n & 0xF) << 12) | (char)(array[++i] & 0x3F) << 6) | (char)(array[++i] & 0x3F));
            }
        }
        return new String(value, 0, count);
    }
}
