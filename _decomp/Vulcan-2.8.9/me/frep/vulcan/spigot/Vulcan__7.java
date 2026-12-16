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

public class Vulcan__7
{
    public final double Vulcan_N;
    public final double Vulcan_h;
    public final double Vulcan_L;
    private static final String Vulcan_m;
    private static final long a;
    private static final String[] b;
    
    public static String spigot() {
        return Vulcan__7.b[5];
    }
    
    public static String nonce() {
        return Vulcan__7.b[0];
    }
    
    public static String resource() {
        return Vulcan__7.b[1];
    }
    
    public Vulcan__7(double vulcan_N, double vulcan_h, double vulcan_L) {
        final long n = Vulcan__7.a ^ 0x378EAE4785FAL;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        final String s = vulcan_b;
        Label_0086: {
            double n5 = 0.0;
            Label_0084: {
                double n3 = 0.0;
                Label_0062: {
                    Label_0045: {
                        double n2 = 0.0;
                        Label_0040: {
                            try {
                                n2 = (n3 = dcmpl(vulcan_N, -0.0));
                                if (s == null) {
                                    break Label_0045;
                                }
                                if (n2 != 0) {
                                    break Label_0040;
                                }
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            vulcan_N = 0.0;
                        }
                        final double n4;
                        n3 = (n4 = dcmpl(vulcan_h, -0.0));
                        try {
                            if (s == null) {
                                break Label_0062;
                            }
                            if (n2 != 0) {
                                break Label_0062;
                            }
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    vulcan_h = 0.0;
                    try {
                        n5 = vulcan_L;
                        if (s == null) {
                            break Label_0084;
                        }
                        n3 = dcmpl(n5, -0.0);
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                if (n3 != 0) {
                    break Label_0086;
                }
            }
            vulcan_L = n5;
        }
        this.Vulcan_N = vulcan_N;
        this.Vulcan_h = vulcan_h;
        this.Vulcan_L = vulcan_L;
    }
    
    public Vulcan__7 Vulcan_H(final Object[] array) {
        final Vulcan__7 vulcan__7 = (Vulcan__7)array[0];
        return new Vulcan__7(vulcan__7.Vulcan_N - this.Vulcan_N, vulcan__7.Vulcan_h - this.Vulcan_h, vulcan__7.Vulcan_L - this.Vulcan_L);
    }
    
    public Vulcan__7 Vulcan_u(final Object[] array) {
        final long n = Vulcan__7.a ^ (long)array[0];
        final double n2 = Vulcan_ej.Vulcan_e(new Object[] { this.Vulcan_N * this.Vulcan_N + this.Vulcan_h * this.Vulcan_h + this.Vulcan_L * this.Vulcan_L });
        try {
            if (n2 < 1.0E-4) {
                return new Vulcan__7(0.0, 0.0, 0.0);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return new Vulcan__7(this.Vulcan_N / n2, this.Vulcan_h / n2, this.Vulcan_L / n2);
    }
    
    public double Vulcan_X(final Object[] array) {
        final Vulcan__7 vulcan__7 = (Vulcan__7)array[0];
        return this.Vulcan_N * vulcan__7.Vulcan_N + this.Vulcan_h * vulcan__7.Vulcan_h + this.Vulcan_L * vulcan__7.Vulcan_L;
    }
    
    public Vulcan__7 Vulcan_T(final Object[] array) {
        final Vulcan__7 vulcan__7 = (Vulcan__7)array[0];
        return new Vulcan__7(this.Vulcan_h * vulcan__7.Vulcan_L - this.Vulcan_L * vulcan__7.Vulcan_h, this.Vulcan_L * vulcan__7.Vulcan_N - this.Vulcan_N * vulcan__7.Vulcan_L, this.Vulcan_N * vulcan__7.Vulcan_h - this.Vulcan_h * vulcan__7.Vulcan_N);
    }
    
    public Vulcan__7 Vulcan_Q(final Object[] array) {
        final Vulcan__7 vulcan__7 = (Vulcan__7)array[0];
        return this.Vulcan_d(new Object[] { vulcan__7.Vulcan_N, vulcan__7.Vulcan_h, vulcan__7.Vulcan_L });
    }
    
    public Vulcan__7 Vulcan_d(final Object[] array) {
        return this.Vulcan_t(new Object[] { -(double)array[0], -(double)array[1], -(double)array[2] });
    }
    
    public Vulcan__7 Vulcan_D(final Object[] array) {
        final Vulcan__7 vulcan__7 = (Vulcan__7)array[0];
        return this.Vulcan_t(new Object[] { vulcan__7.Vulcan_N, vulcan__7.Vulcan_h, vulcan__7.Vulcan_L });
    }
    
    public Vulcan__7 Vulcan_t(final Object[] array) {
        return new Vulcan__7(this.Vulcan_N + (double)array[0], this.Vulcan_h + (double)array[1], this.Vulcan_L + (double)array[2]);
    }
    
    public double Vulcan_N(final Object[] array) {
        final Vulcan__7 vulcan__7 = (Vulcan__7)array[0];
        final double n = vulcan__7.Vulcan_N - this.Vulcan_N;
        final double n2 = vulcan__7.Vulcan_h - this.Vulcan_h;
        final double n3 = vulcan__7.Vulcan_L - this.Vulcan_L;
        return Vulcan_ej.Vulcan_e(new Object[] { n * n + n2 * n2 + n3 * n3 });
    }
    
    public double Vulcan_R(final Object[] array) {
        final Vulcan__7 vulcan__7 = (Vulcan__7)array[0];
        final double n = vulcan__7.Vulcan_N - this.Vulcan_N;
        final double n2 = vulcan__7.Vulcan_h - this.Vulcan_h;
        final double n3 = vulcan__7.Vulcan_L - this.Vulcan_L;
        return n * n + n2 * n2 + n3 * n3;
    }
    
    public double Vulcan_F(final Object[] array) {
        return Vulcan_ej.Vulcan_e(new Object[] { this.Vulcan_N * this.Vulcan_N + this.Vulcan_h * this.Vulcan_h + this.Vulcan_L * this.Vulcan_L });
    }
    
    public Vulcan__7 Vulcan_F(final Object[] array) {
        final Vulcan__7 vulcan__7 = (Vulcan__7)array[0];
        final long longValue = (long)array[1];
        final double doubleValue = (double)array[2];
        final long n = Vulcan__7.a ^ longValue;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        final double n2 = vulcan__7.Vulcan_N - this.Vulcan_N;
        final double n3 = vulcan__7.Vulcan_h - this.Vulcan_h;
        final double n4 = vulcan__7.Vulcan_L - this.Vulcan_L;
        final String s = vulcan_b;
        double n6 = 0.0;
        double n8 = 0.0;
        Label_0117: {
            Label_0102: {
                double n5;
                double n7;
                try {
                    n5 = (n6 = n2 * n2);
                    n7 = (n8 = 1.0000000116860974E-7);
                    if (s == null) {
                        break Label_0117;
                    }
                    final double n9 = dcmpg(n5, n7);
                    if (n9 < 0) {
                        break Label_0102;
                    }
                    break Label_0102;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final double n9 = dcmpg(n5, n7);
                    if (n9 < 0) {
                        return null;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            n6 = doubleValue - this.Vulcan_N;
            n8 = n2;
        }
        final double n10 = n6 / n8;
        Label_0156: {
            double n12 = 0.0;
            Label_0145: {
                double n11;
                try {
                    n11 = (n12 = dcmpl(n10, 0.0));
                    if (n < 0L || s == null) {
                        break Label_0156;
                    }
                    if (n11 >= 0) {
                        break Label_0145;
                    }
                    return null;
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
                try {
                    if (n11 < 0) {
                        return null;
                    }
                    n12 = dcmpg(n10, 1.0);
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            try {
                if (n12 <= 0) {
                    return new Vulcan__7(this.Vulcan_N + n2 * n10, this.Vulcan_h + n3 * n10, this.Vulcan_L + n4 * n10);
                }
            }
            catch (final RuntimeException ex5) {
                throw a(ex5);
            }
        }
        return null;
    }
    
    public Vulcan__7 Vulcan_f(final Object[] array) {
        final Vulcan__7 vulcan__7 = (Vulcan__7)array[0];
        final double doubleValue = (double)array[1];
        final long n = Vulcan__7.a ^ (long)array[2];
        final double n2 = vulcan__7.Vulcan_N - this.Vulcan_N;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        final double n3 = vulcan__7.Vulcan_h - this.Vulcan_h;
        final String s = vulcan_b;
        final double n4 = vulcan__7.Vulcan_L - this.Vulcan_L;
        double n6 = 0.0;
        double n8 = 0.0;
        Label_0114: {
            Label_0100: {
                double n5;
                double n7;
                try {
                    n5 = (n6 = n3 * n3);
                    n7 = (n8 = 1.0000000116860974E-7);
                    if (s == null) {
                        break Label_0114;
                    }
                    final double n9 = dcmpg(n5, n7);
                    if (n9 < 0) {
                        break Label_0100;
                    }
                    break Label_0100;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final double n9 = dcmpg(n5, n7);
                    if (n9 < 0) {
                        return null;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            n6 = doubleValue - this.Vulcan_h;
            n8 = n3;
        }
        final double n10 = n6 / n8;
        Label_0154: {
            double n12 = 0.0;
            Label_0143: {
                double n11;
                try {
                    n11 = (n12 = dcmpl(n10, 0.0));
                    if (n <= 0L || s == null) {
                        break Label_0154;
                    }
                    if (n11 >= 0) {
                        break Label_0143;
                    }
                    return null;
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
                try {
                    if (n11 < 0) {
                        return null;
                    }
                    n12 = dcmpg(n10, 1.0);
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            try {
                if (n12 <= 0) {
                    return new Vulcan__7(this.Vulcan_N + n2 * n10, this.Vulcan_h + n3 * n10, this.Vulcan_L + n4 * n10);
                }
            }
            catch (final RuntimeException ex5) {
                throw a(ex5);
            }
        }
        return null;
    }
    
    public Vulcan__7 Vulcan_m(final Object[] array) {
        final Vulcan__7 vulcan__7 = (Vulcan__7)array[0];
        final int intValue = (int)array[1];
        final double doubleValue = (double)array[2];
        final int intValue2 = (int)array[3];
        final int intValue3 = (int)array[4];
        final long n = ((long)intValue << 48 | (long)intValue2 << 32 >>> 16 | (long)intValue3 << 48 >>> 48) ^ Vulcan__7.a;
        final String vulcan_b = Vulcan__4.Vulcan_b();
        final double n2 = vulcan__7.Vulcan_N - this.Vulcan_N;
        final String s = vulcan_b;
        final double n3 = vulcan__7.Vulcan_h - this.Vulcan_h;
        final double n4 = vulcan__7.Vulcan_L - this.Vulcan_L;
        double n6 = 0.0;
        double n8 = 0.0;
        Label_0164: {
            Label_0150: {
                double n5;
                double n7;
                try {
                    n5 = (n6 = n4 * n4);
                    n7 = (n8 = 1.0000000116860974E-7);
                    if (s == null) {
                        break Label_0164;
                    }
                    final double n9 = dcmpg(n5, n7);
                    if (n9 < 0) {
                        break Label_0150;
                    }
                    break Label_0150;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final double n9 = dcmpg(n5, n7);
                    if (n9 < 0) {
                        return null;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            n6 = doubleValue - this.Vulcan_L;
            n8 = n4;
        }
        final double n10 = n6 / n8;
        Label_0202: {
            double n12 = 0.0;
            Label_0191: {
                double n11;
                try {
                    n11 = (n12 = dcmpl(n10, 0.0));
                    if (intValue3 < 0 || s == null) {
                        break Label_0202;
                    }
                    if (n11 >= 0) {
                        break Label_0191;
                    }
                    return null;
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
                try {
                    if (n11 < 0) {
                        return null;
                    }
                    n12 = dcmpg(n10, 1.0);
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            try {
                if (n12 <= 0) {
                    return new Vulcan__7(this.Vulcan_N + n2 * n10, this.Vulcan_h + n3 * n10, this.Vulcan_L + n4 * n10);
                }
            }
            catch (final RuntimeException ex5) {
                throw a(ex5);
            }
        }
        return null;
    }
    
    @Override
    public String toString() {
        final StringBuilder append = new StringBuilder().append("(").append(this.Vulcan_N);
        final String[] b = Vulcan__7.b;
        return append.append(b[2]).append(this.Vulcan_h).append(b[3]).append(this.Vulcan_L).append(")").toString();
    }
    
    public Vulcan__7 Vulcan_B(final Object[] array) {
        final float floatValue = (float)array[0];
        final float vulcan_s = Vulcan_ej.Vulcan_s(new Object[] { floatValue });
        final float vulcan_F = Vulcan_ej.Vulcan_F(new Object[] { floatValue });
        return new Vulcan__7(this.Vulcan_N, this.Vulcan_h * vulcan_s + this.Vulcan_L * vulcan_F, this.Vulcan_L * vulcan_s - this.Vulcan_h * vulcan_F);
    }
    
    public Vulcan__7 Vulcan_S(final Object[] array) {
        final float floatValue = (float)array[0];
        final float vulcan_s = Vulcan_ej.Vulcan_s(new Object[] { floatValue });
        final float vulcan_F = Vulcan_ej.Vulcan_F(new Object[] { floatValue });
        return new Vulcan__7(this.Vulcan_N * vulcan_s + this.Vulcan_L * vulcan_F, this.Vulcan_h, this.Vulcan_L * vulcan_s - this.Vulcan_N * vulcan_F);
    }
    
    public double Vulcan_E(final Object[] array) {
        return this.Vulcan_N;
    }
    
    public double Vulcan_a(final Object[] array) {
        return this.Vulcan_h;
    }
    
    public double Vulcan_g(final Object[] array) {
        return this.Vulcan_L;
    }
    
    static {
        a = Vulcan_a.a(5641284996501540327L, 3682758549400776385L, MethodHandles.lookup().lookupClass()).a(232344124831202L);
        final long n = Vulcan__7.a ^ 0x922F736D39CL;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[6];
        int n2 = 0;
        String s;
        int n3 = (s = "}~\u0087*\u00ca&\u00e4¬\u001dt\u009e\u0001\u00f9\u00c1¸L\u0018\u00ff\u00f4\u0002\u00c2\u0088\u00e3¹\u000e\u0012)\u0015\u00e7^\u00f5\u00ea\u0083¡?\u00d0\u009e\u00f4b\u00c5\b\b\u00c2\u00f8¹ª\u00d2\u00e7\u008cg\b\u00c2\u00f8¹ª\u00d2\u00e7\u008cg").length();
        int n4 = 16;
        int n5 = -1;
    Label_0140:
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
                                continue Label_0140;
                            }
                            n3 = (s = "\u001cP\u0094K\u001c\u0089\u00f3\u0089\u008d\u00ffA\u0098'\u00ee'}\u0010*\u0081V½\u00c1\u001f\u0099?\u00df\u0010\u0081Cp\u0084>(").length();
                            n4 = 16;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0140;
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
        Vulcan_m = Vulcan__7.b[4];
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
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
