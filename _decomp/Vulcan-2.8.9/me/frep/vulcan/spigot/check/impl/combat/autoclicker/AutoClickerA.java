// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoclicker;

import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.Cipher;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.Vulcan__j;
import me.frep.vulcan.spigot.Vulcan_Qs;
import me.frep.vulcan.spigot.Vulcan_D;
import me.frep.vulcan.spigot.Vulcan_QF;
import com.google.common.collect.Lists;
import me.frep.vulcan.spigot.Vulcan_eR;
import java.util.Deque;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Clicker", type = 'A', complexType = "Limit", description = "Left clicking too quickly.")
public class AutoClickerA extends AbstractCheck
{
    private final Deque Vulcan_X;
    private long Vulcan_k;
    private static final long b;
    private static final String d;
    
    public AutoClickerA(final Vulcan_eR vulcan_eR) {
        final long n = AutoClickerA.b ^ 0x781EF9E1B9D0L;
        final boolean vulcan_I = AutoClickerT.Vulcan_I();
        super(vulcan_eR);
        final boolean b = vulcan_I;
        boolean b3 = false;
        Label_0057: {
            Label_0048: {
                try {
                    this.Vulcan_X = Lists.newLinkedList();
                    this.Vulcan_k = 0L;
                    if (AbstractCheck.Vulcan_K() == 0) {
                        return;
                    }
                    final boolean b2 = b;
                    if (b2) {
                        break Label_0048;
                    }
                    break Label_0048;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final boolean b2 = b;
                    if (b2) {
                        b3 = false;
                        break Label_0057;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            b3 = true;
        }
        AutoClickerT.Vulcan_k(b3);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long l = n ^ 0x5AE22BD6F3F3L;
        final long i = n ^ 0x4D3A39C96C7CL;
        final long j = n ^ 0x5C9757579BD7L;
        final long k = n ^ 0x19C5F617F77DL;
        final boolean vulcan_I = AutoClickerT.Vulcan_I();
        boolean b2 = false;
        Label_0088: {
            boolean b;
            try {
                b = (b2 = vulcan_QF.Vulcan_J(new Object[] { i }));
                if (vulcan_I) {
                    break Label_0088;
                }
                if (b) {
                    break Label_0088;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (!b) {
                    return;
                }
                b2 = this.Vulcan_H(new Object[] { { Vulcan_D.AUTOCLICKER_NON_DIG }, j });
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        if (!b2) {
            final long currentTimeMillis = System.currentTimeMillis();
            final long m = currentTimeMillis - this.Vulcan_k;
            AutoClickerA autoClickerA = null;
            Label_0328: {
                Label_0327: {
                    try {
                        int n2 = this.Vulcan_X.add(m) ? 1 : 0;
                        if (longValue >= 0L) {
                            autoClickerA = this;
                            if (vulcan_I) {
                                break Label_0328;
                            }
                            n2 = this.Vulcan_X.size();
                        }
                        if (n2 != 20) {
                            break Label_0327;
                        }
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                    final double vulcan_G = Vulcan_Qs.Vulcan_G(new Object[] { this.Vulcan_X, k });
                    Label_0263: {
                        double n4 = 0.0;
                        Label_0250: {
                            double n3;
                            try {
                                n3 = (n4 = dcmpl(vulcan_G, (double)Vulcan__j.Vulcan_ic));
                                if (longValue < 0L || vulcan_I) {
                                    break Label_0263;
                                }
                                if (n3 > 0) {
                                    break Label_0250;
                                }
                                break Label_0263;
                            }
                            catch (final RuntimeException ex4) {
                                throw a(ex4);
                            }
                            try {
                                if (n3 <= 0) {
                                    break Label_0263;
                                }
                                n4 = dcmpl(vulcan_G, 5.0);
                            }
                            catch (final RuntimeException ex5) {
                                throw a(ex5);
                            }
                        }
                        try {
                            if (n4 > 0) {
                                this.Vulcan_s(new Object[] { AutoClickerA.d + vulcan_G, l });
                            }
                        }
                        catch (final RuntimeException ex6) {
                            throw a(ex6);
                        }
                    }
                    this.Vulcan_X.clear();
                }
                autoClickerA = this;
            }
            autoClickerA.Vulcan_k = currentTimeMillis;
        }
    }
    
    static {
        b = Vulcan_a.a(5947170243308680999L, 2714135378053561564L, MethodHandles.lookup().lookupClass()).a(272561328549442L);
        final long n = AutoClickerA.b ^ 0x35BC80B32ABL;
        final Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
        final int opmode = 2;
        final SecretKeyFactory instance2 = SecretKeyFactory.getInstance("DES");
        final byte[] key = new byte[8];
        key[0] = (byte)(n >>> 56);
        for (int i = 1; i < 8; ++i) {
            key[i] = (byte)(n << i * 8 >>> 56);
        }
        instance.init(opmode, instance2.generateSecret(new DESKeySpec(key)), new IvParameterSpec(new byte[8]));
        d = b(instance.doFinal("es\u0099:4\f\u00d9e".getBytes("ISO-8859-1"))).intern();
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    private static String b(final byte[] array) {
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
