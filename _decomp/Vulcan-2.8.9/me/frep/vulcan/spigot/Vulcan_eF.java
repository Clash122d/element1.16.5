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
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.Date;
import java.io.File;

public final class Vulcan_ef
{
    private static final String Vulcan_b;
    private static Vulcan__6 Vulcan_G;
    private static File Vulcan_U;
    private static final long a;
    private static final String[] b;
    
    public static void Vulcan_B(final Object[] array) {
        final long l = Vulcan_ef.a ^ (long)array[0] ^ 0x77FFBF12DAECL;
        try {
            Vulcan_ef.Vulcan_G.save(Vulcan_ef.Vulcan_U);
        }
        catch (final Exception ex) {
            final File dataFolder = Vulcan_ez.INSTANCE.Vulcan_p().getDataFolder();
            final StringBuilder sb = new StringBuilder();
            final String[] b = Vulcan_ef.b;
            final File dest = new File(dataFolder, sb.append(b[11]).append(new Date().getTime()).toString());
            Vulcan_ez.INSTANCE.Vulcan_p().getLogger().log(Level.SEVERE, b[1]);
            Vulcan_ez.INSTANCE.Vulcan_p().getLogger().log(Level.SEVERE, b[4] + dest.getName());
            Vulcan_ez.INSTANCE.Vulcan_p().getLogger().log(Level.SEVERE, b[3]);
            Vulcan_ef.Vulcan_U.renameTo(dest);
            Vulcan_H(new Object[] { l });
        }
    }
    
    public static void Vulcan_f(final Object[] array) {
        final long l = Vulcan_ef.a ^ (long)array[0] ^ 0x3360C94BD66CL;
        try {
            Vulcan_ef.Vulcan_G.load(Vulcan_ef.Vulcan_U);
        }
        catch (final Exception ex) {
            final File dataFolder = Vulcan_ez.INSTANCE.Vulcan_p().getDataFolder();
            final StringBuilder sb = new StringBuilder();
            final String[] b = Vulcan_ef.b;
            final File dest = new File(dataFolder, sb.append(b[2]).append(new Date().getTime()).toString());
            Vulcan_ez.INSTANCE.Vulcan_p().getLogger().log(Level.SEVERE, b[5]);
            Vulcan_ez.INSTANCE.Vulcan_p().getLogger().log(Level.SEVERE, b[10] + dest.getName());
            Vulcan_ez.INSTANCE.Vulcan_p().getLogger().log(Level.SEVERE, b[0]);
            Vulcan_ef.Vulcan_U.renameTo(dest);
            Vulcan_H(new Object[] { l });
        }
    }
    
    public static void Vulcan_H(final Object[] array) {
        final long n2;
        final long n = n2 = (Vulcan_ef.a ^ (long)array[0]);
        final long l = n2 ^ 0x67B3EFCCD055L;
        final long i = n2 ^ 0x847693E6283L;
        final long j = n2 ^ 0x8D93BA78427L;
        final int[] vulcan_z = Vulcan__j.Vulcan_z();
        Label_0243: {
            File vulcan_U = null;
            Label_0215: {
                Label_0141: {
                    boolean b2 = false;
                    Label_0092: {
                        Label_0072: {
                            boolean b;
                            try {
                                b = (b2 = Vulcan_ez.INSTANCE.Vulcan_p().getDataFolder().exists());
                                if (vulcan_z != null) {
                                    break Label_0141;
                                }
                                if (!b) {
                                    break Label_0072;
                                }
                                break Label_0092;
                            }
                            catch (final Exception ex) {
                                throw a(ex);
                            }
                            try {
                                if (!b) {
                                    Vulcan_ez.INSTANCE.Vulcan_p().getDataFolder().mkdir();
                                }
                            }
                            catch (final Exception ex2) {
                                throw a(ex2);
                            }
                        }
                        try {
                            Vulcan_ef.Vulcan_U = new File(Vulcan_ez.INSTANCE.Vulcan_p().getDataFolder(), Vulcan_ef.b[12]);
                            if (n <= 0L) {
                                break Label_0243;
                            }
                            vulcan_U = Vulcan_ef.Vulcan_U;
                            if (vulcan_z != null) {
                                break Label_0215;
                            }
                            b2 = vulcan_U.exists();
                        }
                        catch (final Exception ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (n >= 0L) {
                            if (b2) {
                                break Label_0141;
                            }
                            Vulcan_ef.Vulcan_U.getParentFile().mkdirs();
                        }
                        Vulcan__(new Object[] { Vulcan_ez.INSTANCE.Vulcan_p().getResource(Vulcan_ef.b[13]), l, Vulcan_ef.Vulcan_U });
                    }
                    catch (final Exception ex4) {
                        throw a(ex4);
                    }
                }
                final File vulcan_U2 = Vulcan_ef.Vulcan_U;
            }
            Vulcan_ef.Vulcan_G = Vulcan__6.Vulcan_u(new Object[] { j, vulcan_U });
            try {
                final Vulcan__6 vulcan_G = Vulcan_ef.Vulcan_G;
                final File vulcan_U3 = Vulcan_ef.Vulcan_U;
                final VulcanPlugin vulcan_p = Vulcan_ez.INSTANCE.Vulcan_p();
                final String[] b3 = Vulcan_ef.b;
                vulcan_G.Vulcan_N(new Object[] { vulcan_U3, vulcan_p.getResource(b3[13]), { b3[6] }, i });
            }
            catch (final Exception ex5) {}
        }
    }
    
    private static void Vulcan__(final Object[] array) {
        final InputStream inputStream = (InputStream)array[0];
        final long longValue = (long)array[1];
        final File file = (File)array[2];
        final long n = Vulcan_ef.a ^ longValue;
        final int[] vulcan_z = Vulcan__j.Vulcan_z();
        try {
            final FileOutputStream fileOutputStream = new FileOutputStream(file);
            final byte[] array2 = new byte[1024];
            int read;
        Label_0055:
            while ((read = inputStream.read(array2)) > 0) {
                try {
                    fileOutputStream.write(array2, 0, read);
                    do {
                        final int[] array3 = vulcan_z;
                        if (n >= 0L && array3 != null) {
                            return;
                        }
                        if (array3 != null) {
                            continue;
                        }
                        continue Label_0055;
                    } while (n <= 0L);
                }
                catch (final Exception ex) {
                    throw a(ex);
                }
                break;
            }
            fileOutputStream.close();
            inputStream.close();
        }
        catch (final Exception ex2) {
            ex2.printStackTrace();
        }
    }
    
    public static int Vulcan_y(final Object[] array) {
        return Vulcan_ef.Vulcan_G.getInt((String)array[0]);
    }
    
    public static int Vulcan_O(final Object[] array) {
        return Vulcan_y(new Object[] { Vulcan_ef.b[7] });
    }
    
    public static void Vulcan_t(final Object[] array) {
        final long longValue = (long)array[0];
        final String s = (String)array[1];
        final Object o = array[2];
        final long n = Vulcan_ef.a ^ longValue;
        final long l = n ^ 0x717B7D2453A0L;
        final long i = n ^ 0x35E40B7D5F20L;
        Vulcan__j.Vulcan_z();
        Vulcan_ef.Vulcan_G.set(s, o);
        try {
            Vulcan_B(new Object[] { l });
            Vulcan_f(new Object[] { i });
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan__j.Vulcan_W(new int[5]);
            }
        }
        catch (final UnsupportedOperationException ex) {
            throw a(ex);
        }
    }
    
    private Vulcan_ef() {
        throw new UnsupportedOperationException(Vulcan_ef.b[8]);
    }
    
    static {
        a = Vulcan_a.a(6774193142306375997L, -3665519133748107031L, MethodHandles.lookup().lookupClass()).a(212011347023531L);
        final long n = Vulcan_ef.a ^ 0x583B9B693CFAL;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[14];
        int n2 = 0;
        String s;
        int n3 = (s = "ZT\"i\u008fo\u00d9\u0082\u0081º\u0092:\u0019[\u00c8`\u00e2¹\u00de;7'\u009b\u0088Q\u00db*\f\u0094\u0002;\u00ff\f\u00c0\u0088\u0014g\u00f4\u00e59\u0019\u00910\u009f\u00c5\u0086:D\u000b\u00f3\u00eb\u0019(\u000b\u00d6d c\f\u0004\u00d7\u0017\u008c\t\u0018\u00170»S\u00d8\u009c\u0001\u00f8\u00cf\u00d2^\u00ed:D\u0087\u0007\u00d3\u00f4Yq\u00dco\u00d0\u00de\u0010\u00c3\u009fDg\u00c6\u00c2\u001e\u0095¡\u001fLN¤\u00ee\r\u00df8ZT\"i\u008fo\u00d9\u0082\u0081º\u0092:\u0019[\u00c8`\u00e2¹\u00de;7'\u009b\u0088Q\u00db*\f\u0094\u0002;\u00ff\f\u00c0\u0088\u0014g\u00f4\u00e59\u0019\u00910\u009f\u00c5\u0086:D\u000b\u00f3\u00eb\u0019(\u000b\u00d6d8\u008c`\u00d8£Z\u009a\u0097¤\u001b\u00c9\u009c\u00c0|!\u00c8\u0007sN_2Vc¼\u00e9\u0083\u00da\u00d9\u0013\u001c\u00e3\u00ff{¶\u00c7½%\u0014\u00044\u00df¾\u00d3fM\u0083Lz:\u001e\u0018§%\u0082´\rC c\f\u0004\u00d7\u0017\u008c\t\u0018\u00170»S\u00d8\u009c\u0001\u00f8\u00cf\u00d2^\u00ed:D\u0087\u0007\u00d3\u00f4Yq\u00dco\u00d0\u00de\b\u00ca\u00c5\u00e0\u0093%\u00d9}P\u0010½\"L%`\u0005\u00f6\u0089³\u0092\u0007\u0014j\u00db¬\u00c58\u0087q\u0017\u0084\u0007YD`DpO\u0083µ\u00ec\u00f0¤?\u00d3al\u00cd\u009e\u00c3\u0013µ\u009c\u00ff\u0089\u00c6\u009d^\u0097\u00f85\u00d1\u00f9»\u00d5\u0002\u00c2[\u007f\u00cf&\fH\u00dfn°\u001dºm\u00fax¸\u00ca\b\u0082\u0084(@°\u0018\t\u00e88\u008c`\u00d8£Z\u009a\u0097¤\u001b\u00c9\u009c\u00c0|!\u00c8\u0007sN_2Vc¼\u00e9\u0083\u00da\u00d9\u0013\u001c\u00e3\u00ff{¶\u00c7½%\u0014\u00044\u00df¾\u00d3fM\u0083Lz:\u001e\u0018§%\u0082´\rC\u0010\u00c3\u009fDg\u00c6\u00c2\u001e\u0095¡\u001fLN¤\u00ee\r\u00df").length();
        int n4 = 56;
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
                            n3 = (s = ")\u00f1·\u0086\u00fc¤bfJ\u0098¿I\u00d12»\u0083\u0010)\u00f1·\u0086\u00fc¤bfJ\u0098¿I\u00d12»\u0083").length();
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
        Vulcan_b = Vulcan_ef.b[9];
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
