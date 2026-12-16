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

public final class Vulcan_s6
{
    private static final long a;
    private static final String b;
    
    public static boolean Vulcan_F(final Object[] array) {
        final int intValue = (int)array[0];
        final int intValue2 = (int)array[1];
        final long n = Vulcan_s6.a ^ (long)array[2];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        int n3 = 0;
        Label_0076: {
            int n2;
            try {
                n2 = (n3 = Vulcan_ez.INSTANCE.Vulcan_H().Vulcan_b(new Object[0]) - intValue);
                if (vulcan_j == null) {
                    return n3 != 0;
                }
                final int n4 = intValue2;
                if (n2 > n4) {
                    break Label_0076;
                }
                return false;
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            try {
                final int n4 = intValue2;
                if (n2 <= n4) {
                    return false;
                }
                n3 = 1;
            }
            catch (final UnsupportedOperationException ex2) {
                throw a(ex2);
            }
        }
        return n3 != 0;
        n3 = 0;
        return n3 != 0;
    }
    
    public static boolean Vulcan_m(final Object[] array) {
        final long longValue = (long)array[0];
        final long longValue2 = (long)array[1];
        final long n = Vulcan_s6.a ^ (long)array[2];
        final String[] vulcan_j = Vulcan_sT.Vulcan_j();
        long n2 = 0L;
        Label_0072: {
            try {
                n2 = lcmp(System.currentTimeMillis() - longValue, longValue2);
                if (vulcan_j == null) {
                    return n2 != 0L;
                }
                if (n2 <= 0) {
                    break Label_0072;
                }
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            return n2 != 0L;
        }
        return n2 != 0L;
    }
    
    private Vulcan_s6() {
        throw new UnsupportedOperationException(Vulcan_s6.b);
    }
    
    static {
        a = Vulcan_a.a(3807429696281266253L, -2920057511220189176L, MethodHandles.lookup().lookupClass()).a(266278836197415L);
        final long n = Vulcan_s6.a ^ 0x279E9AF72436L;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        b = a(instance.doFinal("\u00df\u0092 \u00ee·-\u0090:\u0011\u00c4 P¢LB\u0096\f!°I\u00ee\u00ecº~\u008d\u00dd\u00f5\u0092zv\u00f1\u00adn\u0007º\u0095h\u0006\u00f7#=\u0088')\rK\u00cb[\u00e7b\u00f7«9\u00c1\u001fW".getBytes("ISO-8859-1"))).intern();
    }
    
    private static UnsupportedOperationException a(final UnsupportedOperationException ex) {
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
