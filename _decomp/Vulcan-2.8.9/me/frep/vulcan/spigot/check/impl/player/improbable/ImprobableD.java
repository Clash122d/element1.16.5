// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.improbable;

import me.frep.vulcan.spigot.Vulcan__j;
import me.frep.vulcan.spigot.Vulcan_D;
import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Improbable", type = 'D', complexType = "Auto Clicker", description = "Too many combined autoclicker violations.")
public class ImprobableD extends AbstractCheck
{
    private long Vulcan_a;
    private static final String b;
    
    public ImprobableD(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long l = n ^ 0x5AE22BD6F3F3L;
        final long i = n ^ 0x4D3A39C96C7CL;
        final long j = n ^ 0x5C9757579BD7L;
        final int vulcan_S = ImprobableF.Vulcan_S();
        int n3 = 0;
        Label_0137: {
            int vulcan_H = 0;
            Label_0122: {
                Label_0081: {
                    int n2;
                    try {
                        n2 = (vulcan_H = (n3 = (vulcan_QF.Vulcan_J(new Object[] { i }) ? 1 : 0)));
                        if (vulcan_S == 0) {
                            break Label_0122;
                        }
                        if (n2 != 0) {
                            break Label_0081;
                        }
                        return;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (n2 == 0) {
                            return;
                        }
                        n3 = (vulcan_H = (this.Vulcan_H(new Object[] { { Vulcan_D.AUTOCLICKER }, j }) ? 1 : 0));
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (vulcan_S == 0) {
                        break Label_0137;
                    }
                    if (vulcan_H == 0) {
                        break Label_0137;
                    }
                    return;
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (vulcan_H != 0) {
                    return;
                }
                n3 = this.Vulcan_B.getAutoClickerViolations();
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
        final int k = n3;
        Label_0194: {
            long n4 = 0L;
            int n5 = 0;
            Label_0192: {
                try {
                    n4 = lcmp(System.currentTimeMillis() - this.Vulcan_a, 60000L);
                    n5 = vulcan_S;
                    if (longValue < 0L) {
                        break Label_0194;
                    }
                    if (n5 == 0) {
                        break Label_0194;
                    }
                    if (n4 >= 0) {
                        break Label_0192;
                    }
                }
                catch (final RuntimeException ex5) {
                    throw a(ex5);
                }
                if (longValue > 0L) {
                    return;
                }
            }
            try {
                final int vulcan_V = Vulcan__j.Vulcan_V;
                if (n4 > n5) {
                    this.Vulcan_s(new Object[] { ImprobableD.b + k, l });
                    this.Vulcan_a = System.currentTimeMillis();
                }
            }
            catch (final RuntimeException ex6) {
                throw a(ex6);
            }
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 28);
        final char[] charArray = "\u001b-0eCBO\u00193!xVGI\u001690co@UG".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0128: {
                if (length > 1) {
                    break Label_0128;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 102;
                        case 1 -> 68;
                        case 2 -> 88;
                        case 3 -> 22;
                        case 4 -> 28;
                        case 5 -> 50;
                        default -> 58;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                b = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
}
