// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security;

import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import java.security.GeneralSecurityException;
import java.security.Key;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.Mac;
import java.util.Arrays;

public class SHA256
{
    private SHA256() {
    }
    
    public static byte[] getHashWithSalt(final byte[] array, final byte[] array2) {
        final byte[] array3 = new byte[array.length + array2.length];
        System.arraycopy(array, 0, array3, 0, array.length);
        System.arraycopy(array2, 0, array3, array.length, array2.length);
        return getHash(array3, true);
    }
    
    public static byte[] getKeyPasswordHash(final String str, final char[] a) {
        final String string = str + "@";
        final byte[] array = new byte[2 * (string.length() + a.length)];
        int n = 0;
        for (int i = 0; i < string.length(); ++i) {
            final char char1 = string.charAt(i);
            array[n++] = (byte)(char1 >> 8);
            array[n++] = (byte)char1;
        }
        for (final char c : a) {
            array[n++] = (byte)(c >> 8);
            array[n++] = (byte)c;
        }
        Arrays.fill(a, '\0');
        return getHash(array, true);
    }
    
    public static byte[] getHMAC(final byte[] array, final byte[] input) {
        return initMac(array).doFinal(input);
    }
    
    private static Mac initMac(byte[] key) {
        if (key.length == 0) {
            key = new byte[] { 0 };
        }
        try {
            final Mac instance = Mac.getInstance("HmacSHA256");
            instance.init(new SecretKeySpec(key, "HmacSHA256"));
            return instance;
        }
        catch (final GeneralSecurityException cause) {
            throw new RuntimeException(cause);
        }
    }
    
    public static byte[] getPBKDF2(final byte[] a, final byte[] array, final int n, final int n2) {
        final byte[] array2 = new byte[n2];
        final Mac initMac = initMac(a);
        final byte[] input = new byte[64 + Math.max(32, array.length + 4)];
        Object doFinal = null;
        int n3 = 1;
        for (int i = 0; i < n2; i += 32) {
            for (int j = 0; j < n; ++j) {
                int len;
                if (j == 0) {
                    System.arraycopy(array, 0, input, 0, array.length);
                    Bits.writeInt(input, array.length, n3);
                    len = array.length + 4;
                }
                else {
                    System.arraycopy(doFinal, 0, input, 0, 32);
                    len = 32;
                }
                initMac.update(input, 0, len);
                doFinal = initMac.doFinal();
                for (int n4 = 0; n4 < 32 && n4 + i < n2; ++n4) {
                    final byte[] array3 = array2;
                    final int n5 = n4 + i;
                    array3[n5] ^= doFinal[n4];
                }
            }
            ++n3;
        }
        Arrays.fill(a, (byte)0);
        return array2;
    }
    
    public static byte[] getHash(final byte[] array, final boolean b) {
        byte[] digest;
        try {
            digest = MessageDigest.getInstance("SHA-256").digest(array);
        }
        catch (final NoSuchAlgorithmException cause) {
            throw new RuntimeException(cause);
        }
        if (b) {
            Arrays.fill(array, (byte)0);
        }
        return digest;
    }
}
