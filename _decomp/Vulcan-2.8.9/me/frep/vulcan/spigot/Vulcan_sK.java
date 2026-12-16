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
import java.io.OutputStream;
import java.awt.Color;
import java.util.Iterator;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Vulcan_sK
{
    private final String Vulcan_F;
    private String Vulcan_y;
    private String Vulcan_k;
    private String Vulcan_W;
    private boolean Vulcan_z;
    private List Vulcan_R;
    private static String[] Vulcan_O;
    private static final long a;
    private static final String[] b;
    
    public Vulcan_sK(final String vulcan_F) {
        this.Vulcan_R = new ArrayList();
        this.Vulcan_F = vulcan_F;
    }
    
    public void Vulcan_R(final Object[] array) {
        this.Vulcan_y = (String)array[0];
    }
    
    public void Vulcan_V(final Object[] array) {
        this.Vulcan_k = (String)array[0];
    }
    
    public void Vulcan_S(final Object[] array) {
        this.Vulcan_W = (String)array[0];
    }
    
    public void Vulcan_y(final Object[] array) {
        this.Vulcan_z = (boolean)array[0];
    }
    
    public void Vulcan_q(final Object[] array) {
        this.Vulcan_R.add(array[0]);
    }
    
    public void Vulcan_g(final Object[] array) {
        final long n = Vulcan_sK.a ^ (long)array[0];
        final long n2 = n ^ 0x193C6FAAEE92L;
        final String[] vulcan_j = Vulcan_j();
        Label_0059: {
            Vulcan_sK vulcan_sK = null;
            Label_0051: {
                try {
                    vulcan_sK = this;
                    if (vulcan_j == null) {
                        break Label_0059;
                    }
                    final String s = this.Vulcan_y;
                    if (s == null) {
                        break Label_0051;
                    }
                    break Label_0059;
                }
                catch (final IOException ex) {
                    throw a(ex);
                }
                try {
                    final String s = this.Vulcan_y;
                    if (s != null) {
                        break Label_0059;
                    }
                    vulcan_sK = this;
                }
                catch (final IOException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (vulcan_sK.Vulcan_R.isEmpty()) {
                    throw new IllegalArgumentException(Vulcan_sK.b[9]);
                }
            }
            catch (final IOException ex3) {
                throw a(ex3);
            }
        }
        final Vulcan_i vulcan_i2;
        final Vulcan_i vulcan_i = vulcan_i2 = new Vulcan_i(this, null);
        final String[] b = Vulcan_sK.b;
        vulcan_i2.Vulcan_D(new Object[] { b[0], n2, this.Vulcan_y });
        vulcan_i.Vulcan_D(new Object[] { b[2], n2, this.Vulcan_k });
        vulcan_i.Vulcan_D(new Object[] { b[24], n2, this.Vulcan_W });
        vulcan_i.Vulcan_D(new Object[] { b[20], n2, this.Vulcan_z });
        if (!this.Vulcan_R.isEmpty()) {
            final ArrayList list = new ArrayList();
            final Iterator iterator = this.Vulcan_R.iterator();
        Label_0318_Outer:
            while (true) {
                while (true) {
                    Label_1575: {
                        if (!iterator.hasNext()) {
                            break Label_1575;
                        }
                        final Object next = iterator.next();
                        final Vulcan_sf vulcan_sf = (Vulcan_sf)next;
                        final Vulcan_i vulcan_i3 = new Vulcan_i(this, null);
                        Vulcan_sf vulcan_sf2 = null;
                        Object[] array2 = null;
                        Label_0614: {
                            Label_0610: {
                                Label_0608: {
                                    Label_0500: {
                                        try {
                                            vulcan_i3.Vulcan_D(new Object[] { Vulcan_sK.b[18], n2, vulcan_sf.Vulcan_h(new Object[0]) });
                                            vulcan_i3.Vulcan_D(new Object[] { Vulcan_sK.b[10], n2, vulcan_sf.Vulcan_m(new Object[0]) });
                                            vulcan_i3.Vulcan_D(new Object[] { Vulcan_sK.b[15], n2, vulcan_sf.Vulcan_w(new Object[0]) });
                                            if (vulcan_j == null) {
                                                break;
                                            }
                                            final Vulcan_sf vulcan_sf3;
                                            vulcan_sf2 = (vulcan_sf3 = vulcan_sf);
                                            final String[] array3;
                                            array2 = (array3 = vulcan_j);
                                            final long n3 = n;
                                            final long n4 = 0L;
                                            final long n5 = lcmp(n3, n4);
                                            if (n5 <= 0) {
                                                break Label_0614;
                                            }
                                            if (array3 != null) {
                                                break Label_0500;
                                            }
                                            break Label_0610;
                                        }
                                        catch (final IOException ex4) {
                                            throw a(ex4);
                                        }
                                        try {
                                            final Vulcan_sf vulcan_sf3;
                                            vulcan_sf2 = (vulcan_sf3 = vulcan_sf);
                                            final String[] array3;
                                            array2 = (array3 = vulcan_j);
                                            final long n3 = n;
                                            final long n4 = 0L;
                                            final long n5 = lcmp(n3, n4);
                                            if (n5 <= 0) {
                                                break Label_0614;
                                            }
                                            if (array3 == null) {
                                                break Label_0610;
                                            }
                                            if (vulcan_sf3.Vulcan_G(new Object[0]) == null) {
                                                break Label_0608;
                                            }
                                        }
                                        catch (final IOException ex5) {
                                            throw a(ex5);
                                        }
                                    }
                                    final Color vulcan_G = vulcan_sf.Vulcan_G(new Object[0]);
                                    vulcan_i3.Vulcan_D(new Object[] { Vulcan_sK.b[26], n2, ((vulcan_G.getRed() << 8) + vulcan_G.getGreen() << 8) + vulcan_G.getBlue() });
                                }
                                vulcan_sf2 = vulcan_sf;
                            }
                            array2 = new Object[0];
                        }
                        final Vulcan_sv vulcan_V = vulcan_sf2.Vulcan_V(array2);
                        final Vulcan_K vulcan_g = vulcan_sf.Vulcan_g(new Object[0]);
                        final Vulcan_Qa vulcan_M = vulcan_sf.Vulcan_M(new Object[0]);
                        final Vulcan_sr vulcan_Y = vulcan_sf.Vulcan_Y(new Object[0]);
                        final List vulcan_v = vulcan_sf.Vulcan_v(new Object[0]);
                        if (vulcan_V != null) {
                            final Vulcan_i vulcan_i5;
                            final Vulcan_i vulcan_i4 = vulcan_i5 = new Vulcan_i(this, null);
                            final String[] b2 = Vulcan_sK.b;
                            vulcan_i5.Vulcan_D(new Object[] { b2[22], n2, Vulcan_sv.Vulcan_J(new Object[] { vulcan_V }) });
                            vulcan_i4.Vulcan_D(new Object[] { b2[11], n2, Vulcan_sv.Vulcan_A(new Object[] { vulcan_V }) });
                            vulcan_i3.Vulcan_D(new Object[] { b2[25], n2, vulcan_i4 });
                        }
                        if (vulcan_g != null) {
                            final Vulcan_i vulcan_i6 = new Vulcan_i(this, null);
                            final String[] b3 = Vulcan_sK.b;
                            vulcan_i6.Vulcan_D(new Object[] { b3[8], n2, Vulcan_K.Vulcan_b(new Object[] { vulcan_g }) });
                            vulcan_i3.Vulcan_D(new Object[] { b3[7], n2, vulcan_i6 });
                        }
                        if (vulcan_M != null) {
                            final Vulcan_i vulcan_i7 = new Vulcan_i(this, null);
                            final String[] b4 = Vulcan_sK.b;
                            vulcan_i7.Vulcan_D(new Object[] { b4[8], n2, Vulcan_Qa.Vulcan_g(new Object[] { vulcan_M }) });
                            vulcan_i3.Vulcan_D(new Object[] { b4[21], n2, vulcan_i7 });
                        }
                        if (vulcan_Y != null) {
                            final Vulcan_i vulcan_i9;
                            final Vulcan_i vulcan_i8 = vulcan_i9 = new Vulcan_i(this, null);
                            final String[] b5 = Vulcan_sK.b;
                            vulcan_i9.Vulcan_D(new Object[] { b5[17], n2, Vulcan_sr.Vulcan_r(new Object[] { vulcan_Y }) });
                            vulcan_i8.Vulcan_D(new Object[] { b5[8], n2, Vulcan_sr.Vulcan_b(new Object[] { vulcan_Y }) });
                            vulcan_i8.Vulcan_D(new Object[] { b5[1], n2, Vulcan_sr.Vulcan_F(new Object[] { vulcan_Y }) });
                            vulcan_i3.Vulcan_D(new Object[] { b5[19], n2, vulcan_i8 });
                        }
                        final ArrayList list2 = new ArrayList();
                    Label_1570:
                        while (true) {
                            for (final Vulcan_ss vulcan_ss : vulcan_v) {
                                final Vulcan_i vulcan_i10 = new Vulcan_i(this, null);
                                String[] array4 = null;
                                Label_1572: {
                                    try {
                                        vulcan_i10.Vulcan_D(new Object[] { Vulcan_sK.b[27], n2, Vulcan_ss.Vulcan_S(new Object[] { vulcan_ss }) });
                                        vulcan_i10.Vulcan_D(new Object[] { Vulcan_sK.b[3], n2, Vulcan_ss.Vulcan_d(new Object[] { vulcan_ss }) });
                                        vulcan_i10.Vulcan_D(new Object[] { Vulcan_sK.b[6], n2, Vulcan_ss.Vulcan_I(new Object[] { vulcan_ss }) });
                                        list2.add(vulcan_i10);
                                        do {
                                            array4 = vulcan_j;
                                            if (n <= 0L) {
                                                break Label_1572;
                                            }
                                            if (array4 == null) {
                                                break Label_1570;
                                            }
                                            if (vulcan_j == null) {
                                                continue Label_0318_Outer;
                                            }
                                            continue Label_1570;
                                        } while (n <= 0L);
                                    }
                                    catch (final IOException ex6) {
                                        throw a(ex6);
                                    }
                                    int vulcan_U = AbstractCheck.Vulcan_U();
                                    AbstractCheck.Vulcan_y(++vulcan_U);
                                    break;
                                }
                                if (array4 == null) {
                                    break Label_1575;
                                }
                                continue Label_0318_Outer;
                            }
                            vulcan_i3.Vulcan_D(new Object[] { Vulcan_sK.b[4], n2, list2.toArray() });
                            list.add(vulcan_i3);
                            continue Label_1570;
                        }
                    }
                    Object next;
                    final Vulcan_sf vulcan_sf4 = (Vulcan_sf)(next = vulcan_i);
                    final String[] b6 = Vulcan_sK.b;
                    if (n >= 0L) {
                        ((Vulcan_i)vulcan_sf4).Vulcan_D(new Object[] { b6[16], n2, list.toArray() });
                        break;
                    }
                    continue;
                }
            }
        }
        final HttpsURLConnection httpsURLConnection2;
        final HttpsURLConnection httpsURLConnection = httpsURLConnection2 = (HttpsURLConnection)new URL(this.Vulcan_F).openConnection();
        final String[] b7 = Vulcan_sK.b;
        httpsURLConnection2.addRequestProperty(b7[12], b7[14]);
        httpsURLConnection.addRequestProperty(b7[13], b7[5]);
        httpsURLConnection.setDoOutput(true);
        httpsURLConnection.setRequestMethod(b7[23]);
        final OutputStream outputStream = httpsURLConnection.getOutputStream();
        outputStream.write(vulcan_i.toString().getBytes());
        outputStream.flush();
        outputStream.close();
        httpsURLConnection.getInputStream().close();
        httpsURLConnection.disconnect();
    }
    
    public static void Vulcan_L(final String[] vulcan_O) {
        Vulcan_sK.Vulcan_O = vulcan_O;
    }
    
    public static String[] Vulcan_j() {
        return Vulcan_sK.Vulcan_O;
    }
    
    static {
        a = Vulcan_a.a(-6878768531756727321L, 8243761812075260706L, MethodHandles.lookup().lookupClass()).a(33561145928173L);
        final String[] array = new String[4];
        final long n = Vulcan_sK.a ^ 0x1E66156ECF25L;
        Vulcan_L(array);
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        final String[] b2 = new String[28];
        int n2 = 0;
        String s;
        int n3 = (s = "\u00c7\u007f\u0090\"\u00e7A\u00e3\u0014\u0010O\u0013\u00c4\u0086\u00e9Mwxvr\u00c6\u008d\u00e3\u00ec\u00dbe\u0010\u00adU\u0087\u00f9-T\u00816\u00e7I\u00c0¹\u0012»\u00fd½\bZdZ\u00ed\u0000\u00ef\u0001R\b8\u00c9\u00f1\u00f3\u008d*\u008f?\u00102\u0003\u00f6\ru\u0002\u00c7^´*\u009ai\u0092G\u00ce\u00c1\b\u008dS~`\u0099o^\u00d6\b\u00ff,gHm5\u001f\u00ca\b\u008e\u00c2\u001bI\u00c5\u0096U=0\u0085\u009c³L.\u00c7Y\u001d#\u00e7\u00dd\u00cf\u0002\u00ee®\u00e9\u0017\u0003ª\u0000\u0094\u0005\u00851qzO\u0094>H\u00d8UdmX\u0093xS¬\u00c4\u001d\u00feYhi\u00e4\u0090b\u0010\u00dflS\u001aN]\u00ca\u00dd\u001b\u00f6\u00f6\u00ff\u00f5f\u00f5\u00e0\u0010O\u0013\u00c4\u0086\u00e9Mwxvr\u00c6\u008d\u00e3\u00ec\u00dbe\u0010\u008a«\u0012?\b\u00dd\u00df³\u0003\rsn\u00f7\u00fa\u00c7\u00f8\u0010\u00cf£\u008f\u0096´\u001e\u00e8\u00f4¨\u008ce\u000e\u00f8h-\u00df\u0018\u00c4/@±\u0081\u00d3\u00dc\u001d\u00f1£±¥\u000f\u00d8?\u00f1\u00d7'=\u00f6l\u00eb\u0092\u00f4\b\u008e\u00c2\u001bI\u00c5\u0096U=\b/\f\u00e8\u00fb\u00f4\u00e7\u00e5\u00c6\b\u007f¶\u00dd±\u00f9\u0005y\u0007\b\u0019\\\u0011±g\"\\g\b\u00e6\u00c1\u0004D\u0017\u00c5\u00ed\u0099\b*¸W*\u0099¤³y\u0010S®\"\u00d9W»25\u00dd\u00fc\u00c1t\u007f\u00e5Q6\bg\\U#\u0089g\u00e4\u00fe\b\u00df4X\u0001x\u00ee\u0088\u00e0\u0010\u0087¶\u00cekH;©%'\u008du\u0001+\u007fG¨\b\u0083¾\u00d5\u00fdR'\u00db\u00e5").length();
        int n4 = 8;
        int n5 = -1;
    Label_0150:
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
                                continue Label_0150;
                            }
                            n3 = (s = "\u008dP\u00c0\u00f3\u000b[|\u008b\b\u007f¶\u00dd±\u00f9\u0005y\u0007").length();
                            n4 = 8;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s.charAt(n5);
                                break;
                            }
                            break Label_0150;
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
    
    private static IOException a(final IOException ex) {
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
