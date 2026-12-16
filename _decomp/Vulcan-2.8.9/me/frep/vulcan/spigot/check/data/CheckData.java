// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.data;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.List;
import me.frep.vulcan.api.check.ICheckData;

public class CheckData implements ICheckData
{
    private boolean Vulcan_E;
    private boolean Vulcan_H;
    private boolean Vulcan_b;
    private boolean Vulcan_j;
    private boolean Vulcan_w;
    private int Vulcan_f;
    private int Vulcan_t;
    private int Vulcan_I;
    private int Vulcan_e;
    private int Vulcan_W;
    private int Vulcan_r;
    private int Vulcan_U;
    private int Vulcan_K;
    private double Vulcan_d;
    private double Vulcan_y;
    private double Vulcan_P;
    private double Vulcan_z;
    private List Vulcan_D;
    private String Vulcan_p;
    private static String Vulcan_C;
    private static final long a;
    private static final String[] b;
    
    public CheckData(final String vulcan_p) {
        final long n = CheckData.a ^ 0x7E138935643BL;
        Vulcan_l();
        this.Vulcan_p = vulcan_p;
        try {
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_p("ds9jXb");
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    @Override
    public String toString() {
        final long n = CheckData.a ^ 0x6F4C8CE95BB6L;
        final String vulcan_l = Vulcan_l();
        final StringBuilder sb = new StringBuilder();
        final String[] b = CheckData.b;
        final String string = sb.append(b[0]).append(this.Vulcan_p).append(b[3]).append(this.Vulcan_E).append(b[2]).append(this.Vulcan_H).append(b[1]).append(this.Vulcan_b).append("}").toString();
        if (vulcan_l == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return string;
    }
    
    @Override
    public boolean isEnabled() {
        return this.Vulcan_E;
    }
    
    @Override
    public boolean isPunishable() {
        return this.Vulcan_H;
    }
    
    @Override
    public boolean isBroadcastPunishment() {
        return this.Vulcan_b;
    }
    
    @Override
    public boolean isHotbarShuffle() {
        return this.Vulcan_j;
    }
    
    @Override
    public boolean isRandomRotation() {
        return this.Vulcan_w;
    }
    
    @Override
    public int getMaxViolations() {
        return this.Vulcan_f;
    }
    
    @Override
    public int getAlertInterval() {
        return this.Vulcan_t;
    }
    
    @Override
    public int getMinimumVlToNotify() {
        return this.Vulcan_I;
    }
    
    @Override
    public int getMaxPing() {
        return this.Vulcan_e;
    }
    
    @Override
    public int getMinimumVlToRandomlyRotate() {
        return this.Vulcan_W;
    }
    
    @Override
    public int getMinimumVlToShuffleHotbar() {
        return this.Vulcan_r;
    }
    
    @Override
    public double getMinimumTps() {
        return this.Vulcan_d;
    }
    
    @Override
    public double getMaxBuffer() {
        return this.Vulcan_y;
    }
    
    @Override
    public double getBufferDecay() {
        return this.Vulcan_P;
    }
    
    @Override
    public double getBufferMultiple() {
        return this.Vulcan_z;
    }
    
    @Override
    public List getPunishmentCommands() {
        return this.Vulcan_D;
    }
    
    @Override
    public int getRandomRotationInterval() {
        return this.Vulcan_U;
    }
    
    public int Vulcan_O(final Object[] array) {
        return this.Vulcan_e;
    }
    
    public int Vulcan_w(final Object[] array) {
        return this.Vulcan_W;
    }
    
    public int Vulcan_t(final Object[] array) {
        return this.Vulcan_r;
    }
    
    public int Vulcan_k(final Object[] array) {
        return this.Vulcan_K;
    }
    
    public String Vulcan_v(final Object[] array) {
        return this.Vulcan_p;
    }
    
    public void Vulcan__(final Object[] array) {
        this.Vulcan_E = (boolean)array[0];
    }
    
    public void Vulcan_H(final Object[] array) {
        this.Vulcan_H = (boolean)array[0];
    }
    
    public void Vulcan_o(final Object[] array) {
        this.Vulcan_b = (boolean)array[0];
    }
    
    public void Vulcan_v(final Object[] array) {
        this.Vulcan_j = (boolean)array[0];
    }
    
    public void Vulcan_q(final Object[] array) {
        this.Vulcan_w = (boolean)array[0];
    }
    
    public void Vulcan_P(final Object[] array) {
        this.Vulcan_f = (int)array[0];
    }
    
    public void Vulcan_M(final Object[] array) {
        this.Vulcan_t = (int)array[0];
    }
    
    public void Vulcan_d(final Object[] array) {
        this.Vulcan_I = (int)array[0];
    }
    
    public void Vulcan_S(final Object[] array) {
        this.Vulcan_e = (int)array[0];
    }
    
    public void Vulcan_O(final Object[] array) {
        this.Vulcan_W = (int)array[0];
    }
    
    public void Vulcan_u(final Object[] array) {
        this.Vulcan_r = (int)array[0];
    }
    
    public void Vulcan_F(final Object[] array) {
        this.Vulcan_U = (int)array[0];
    }
    
    public void Vulcan_A(final Object[] array) {
        this.Vulcan_K = (int)array[0];
    }
    
    public void Vulcan_I(final Object[] array) {
        this.Vulcan_d = (double)array[0];
    }
    
    public void Vulcan_r(final Object[] array) {
        this.Vulcan_y = (double)array[0];
    }
    
    public void Vulcan_L(final Object[] array) {
        this.Vulcan_P = (double)array[0];
    }
    
    public void Vulcan_l(final Object[] array) {
        this.Vulcan_z = (double)array[0];
    }
    
    public void Vulcan_T(final Object[] array) {
        this.Vulcan_D = (List)array[0];
    }
    
    public void Vulcan_s(final Object[] array) {
        this.Vulcan_p = (String)array[0];
    }
    
    public static void Vulcan_p(final String vulcan_C) {
        CheckData.Vulcan_C = vulcan_C;
    }
    
    public static String Vulcan_l() {
        return CheckData.Vulcan_C;
    }
    
    static {
        a = Vulcan_a.a(-5992892471776682275L, -4983164195644229002L, MethodHandles.lookup().lookupClass()).a(144397611488300L);
        final String s = "RKB3Qb";
        final long n = CheckData.a ^ 0x27B7BFE75277L;
        Vulcan_p(s);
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
        String s2;
        int n3 = (s2 = "t\u0007\u00d3\u001a{c\u00de´1\u008f\u00f4¸\u00eb\u00ed}\u0000\u0018se\u00ffd¢¸¤a\u00f9\u0019\u00feRd\u00db¤\u0002\u008cyzyd\u00e2\u009f\u00d5").length();
        int n4 = 16;
        int n5 = -1;
    Label_0144:
        while (true) {
            while (true) {
                ++n5;
                final String s3 = s2;
                final int beginIndex = n5;
                String s4 = s3.substring(beginIndex, beginIndex + n4);
                int n6 = -1;
                while (true) {
                    final String intern = a(instance.doFinal(s4.getBytes("ISO-8859-1"))).intern();
                    switch (n6) {
                        default: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s2.charAt(n5);
                                continue Label_0144;
                            }
                            n3 = (s2 = "\u0007\u0006\u00e7\u00f5[\u001fªD\u00d4£\"Q\u009d\u00f4\u001f\u0090\u0010\tµ\u0089\u00f0*\u00c1\u00f4\u00ee\u00f5ºS\f¥r\u00c0\u009c").length();
                            n4 = 16;
                            n5 = -1;
                            break;
                        }
                        case 0: {
                            b2[n2++] = intern;
                            if ((n5 += n4) < n3) {
                                n4 = s2.charAt(n5);
                                break;
                            }
                            break Label_0144;
                        }
                    }
                    ++n5;
                    final String s5 = s2;
                    final int beginIndex2 = n5;
                    s4 = s5.substring(beginIndex2, beginIndex2 + n4);
                    n6 = 0;
                }
            }
            break;
        }
        b = b2;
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
