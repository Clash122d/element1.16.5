// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.bukkit;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public abstract class Vulcan_eK
{
    final String Vulcan_F;
    private static int[] Vulcan_H;
    private static final long a;
    private static final String[] b;
    
    Vulcan_eK(final String vulcan_F) {
        final long n = Vulcan_eK.a ^ 0x46A04EFBF7BEL;
        final int[] vulcan__ = Vulcan__();
        final int[] array = vulcan__;
        Label_0040: {
            try {
                final String s = vulcan_F;
                if (array != null) {
                    break Label_0040;
                }
                if (vulcan_F == null) {
                    break Label_0040;
                }
            }
            catch (final IllegalArgumentException ex) {
                throw a(ex);
            }
            final String s = vulcan_F;
            try {
                if (s.isEmpty()) {
                    throw new IllegalArgumentException(Vulcan_eK.b[0]);
                }
            }
            catch (final IllegalArgumentException ex2) {
                throw a(ex2);
            }
        }
        this.Vulcan_F = vulcan_F;
    }
    
    private JsonObject Vulcan_W(final Object[] array) {
        final long n = Vulcan_eK.a ^ (long)array[0];
        final long l = n ^ 0x1CA62186E5D8L;
        final JsonObject jsonObject = new JsonObject();
        final int[] vulcan__ = Vulcan__();
        jsonObject.addProperty(Vulcan_eK.b[3], this.Vulcan_F);
        final int[] array2 = vulcan__;
        try {
            final JsonObject vulcan_G = this.Vulcan_G(new Object[] { l });
            JsonObject jsonObject2 = null;
            Label_0099: {
                try {
                    jsonObject2 = vulcan_G;
                    if (array2 != null) {
                        break Label_0099;
                    }
                    if (jsonObject2 != null) {
                        break Label_0099;
                    }
                }
                catch (final Throwable t) {
                    throw a(t);
                }
                return null;
            }
            jsonObject2.add(Vulcan_eK.b[1], (JsonElement)vulcan_G);
        }
        catch (final Throwable thrown) {
            try {
                if (n > 0L) {
                    if (Metrics.access$100()) {
                        Bukkit.getLogger().log(Level.WARNING, Vulcan_eK.b[2] + this.Vulcan_F, thrown);
                    }
                }
            }
            catch (final Throwable t2) {
                throw a(t2);
            }
            return null;
        }
        return jsonObject;
    }
    
    protected abstract JsonObject Vulcan_G(final Object[] p0);
    
    static JsonObject Vulcan_F(final Object[] array) {
        return ((Vulcan_eK)array[0]).Vulcan_W(new Object[] { Vulcan_eK.a ^ (long)array[1] ^ 0x39A98BAEC38BL });
    }
    
    public static void Vulcan_M(final int[] vulcan_H) {
        Vulcan_eK.Vulcan_H = vulcan_H;
    }
    
    public static int[] Vulcan__() {
        return Vulcan_eK.Vulcan_H;
    }
    
    static {
        a = Vulcan_a.a(4767577932173625785L, 386356240792141890L, MethodHandles.lookup().lookupClass()).a(117820408477662L);
        final int[] array = null;
        final long n = Vulcan_eK.a ^ 0x5BF8A0257D15L;
        Vulcan_M(array);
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
        int n3 = (s = "\u00d2\u00e3¯\u000b\u0019$¿\u0081\u0084H\u00fav\u0011\u0084\u0004\u00eei\u00c3/)\u00d6\u00c4\b*\u0095g\u00fa}\u0088\u00ee¦\u00c6\u00c9¢@§i¬\u00d00\bQ\u00cf;°¦º\u00ee4").length();
        int n4 = 40;
        int n5 = -1;
    Label_0143:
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
                                continue Label_0143;
                            }
                            n3 = (s = "'U\u009e\u00c1\u0095M\u00cdµ\u001c\u00d4j\u008d\u00c9\u0096\u00cb\u0002\u007fc*54{\u00d1E\u00c4Q\u00835\u00f9²\u00ecuhHc°\u0095|A/Q\u00eb\u009f\rp¥}\u00c3\b\u00d3A!\u001a \u00de\u00ef\u0010").length();
                            n4 = 48;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0143;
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
    }
    
    private static Throwable a(final Throwable t) {
        return t;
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
