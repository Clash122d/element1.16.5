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
import java.util.function.Predicate;
import java.util.Arrays;
import java.io.IOException;
import java.util.Objects;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.Collections;
import java.util.List;

public class Vulcan_e2
{
    private Vulcan_et Vulcan_m;
    private Object Vulcan_B;
    private final List Vulcan_W;
    private static boolean Vulcan_I;
    private static final long a;
    private static final String[] b;
    
    public Vulcan_e2() {
        final long n = Vulcan_e2.a ^ 0x4DA967464850L;
        final boolean vulcan_V = Vulcan_V();
        final boolean b = vulcan_V;
        this.Vulcan_W = Collections.singletonList(new Vulcan_e4());
        if (!b) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    public void Vulcan_V(final Object[] array) {
        this.Vulcan_m = new Vulcan_et(VulcanPlugin.class.getClassLoader(), this.Vulcan_g(new Object[] { Vulcan_e2.a ^ (long)array[0] ^ 0x51B6FECB902DL }));
        try {
            final Class class1 = this.Vulcan_m.findClass(Vulcan_e2.b[1]);
            try {
                if (class1 != null) {
                    this.Vulcan_B = class1.getConstructor((Class[])new Class[0]).newInstance(new Object[0]);
                }
            }
            catch (final Exception ex) {
                throw a(ex);
            }
        }
        catch (final Exception ex2) {
            Bukkit.getPluginManager().disablePlugin((Plugin)Vulcan_ez.INSTANCE.Vulcan_p());
        }
    }
    
    private Vulcan_sc Vulcan_g(final Object[] array) {
        final long n = Vulcan_e2.a ^ (long)array[0];
        final boolean vulcan_V = Vulcan_V();
        final InputStream resourceAsStream = Vulcan_e2.class.getClassLoader().getResourceAsStream(this.Vulcan_m(new Object[0]));
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        final boolean b = vulcan_V;
        final byte[] array2 = new byte[16384];
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        Label_0141: {
            try {
                int read;
            Label_0057:
                while ((read = Objects.requireNonNull(resourceAsStream).read(array2, 0, array2.length)) != -1) {
                    try {
                        byteArrayOutputStream2 = byteArrayOutputStream;
                        if (n < 0L) {
                            break Label_0141;
                        }
                        byteArrayOutputStream2.write(array2, 0, read);
                        while (b) {
                            if (b) {
                                continue Label_0057;
                            }
                            if (n >= 0L) {
                                break;
                            }
                        }
                    }
                    catch (final IOException ex) {
                        throw a(ex);
                    }
                    break;
                }
            }
            catch (final IOException ex2) {
                Bukkit.getPluginManager().disablePlugin((Plugin)Vulcan_ez.INSTANCE.Vulcan_p());
            }
        }
        final byte[] byteArray = byteArrayOutputStream2.toByteArray();
        final Vulcan_ey vulcan_ey = (Vulcan_ey)this.Vulcan_A(new Object[0]).stream().filter(Vulcan_e2::lambda$generateEncClazzInstance$0).findAny().orElse(null);
        try {
            if (vulcan_ey == null) {
                return null;
            }
        }
        catch (final IOException ex3) {
            throw a(ex3);
        }
        final int n2 = 3;
        final int n3 = 16;
        final byte[] copyOfRange = Arrays.copyOfRange(byteArray, byteArray.length - (n2 + n3), byteArray.length - n2);
        final int n4 = byteArray.length - (n2 + n3 + 16);
        return new Vulcan_sc(vulcan_ey, Arrays.copyOfRange(byteArray, 0, n4), Arrays.copyOfRange(byteArray, n4, byteArray.length - (n2 + n3)), copyOfRange);
    }
    
    public String Vulcan_m(final Object[] array) {
        return Vulcan_e2.b[0];
    }
    
    public Vulcan_et Vulcan_r(final Object[] array) {
        return this.Vulcan_m;
    }
    
    public Object Vulcan_t(final Object[] array) {
        return this.Vulcan_B;
    }
    
    public List Vulcan_A(final Object[] array) {
        return this.Vulcan_W;
    }
    
    private static boolean lambda$generateEncClazzInstance$0(final String anObject, final Vulcan_ey vulcan_ey) {
        return vulcan_ey.Vulcan_J(new Object[0]).equals(anObject);
    }
    
    public static void Vulcan_J(final boolean vulcan_I) {
        Vulcan_e2.Vulcan_I = vulcan_I;
    }
    
    public static boolean Vulcan_V() {
        return Vulcan_e2.Vulcan_I;
    }
    
    public static boolean Vulcan_F() {
        final boolean vulcan_V = Vulcan_V();
        try {
            if (!vulcan_V) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(-6654126109138086389L, -118780966234413626L, MethodHandles.lookup().lookupClass()).a(87292880895768L);
        final boolean b2 = true;
        final long n = Vulcan_e2.a ^ 0x6F4103074E0BL;
        Vulcan_J(b2);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b3 = new String[2];
        int n2 = 0;
        final String s;
        final int length = (s = ">\u00d5\u0018E6\u0080\u00e8Q\u0015\u0080\u008b\u00d2\u00faD\u00e9Z k¶,\u009bº\u00fd\u009aY\u00c2\u001f\u00ff¿\u0015Ub\u00d2\u00daN\u00c9\u0085\u008b\u0098\u00cf\u0018\u0091\u00c7·\u00e9B.\u0091y").length();
        int char1 = 16;
        int index = -1;
        while (true) {
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            b3[n2++] = a(instance.doFinal(s2.substring(beginIndex, beginIndex + char1).getBytes("ISO-8859-1"))).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        b = b3;
    }
    
    private static Exception a(final Exception ex) {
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
