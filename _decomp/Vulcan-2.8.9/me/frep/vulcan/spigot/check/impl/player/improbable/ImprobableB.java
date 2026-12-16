// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.improbable;

import me.frep.vulcan.spigot.Vulcan__j;
import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Improbable", type = 'B', complexType = "Movement", experimental = false, description = "Too many combined movement violations.")
public class ImprobableB extends AbstractCheck
{
    private long Vulcan_t;
    private static final String b;
    
    public ImprobableB(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long l = n ^ 0x5AE22BD6F3F3L;
        final long i = n ^ 0x42951C5E3CD3L;
        final int vulcan_S = ImprobableF.Vulcan_S();
        int n3 = 0;
        Label_0076: {
            int n2;
            try {
                n2 = (n3 = (vulcan_QF.Vulcan_s(new Object[] { i }) ? 1 : 0));
                if (vulcan_S == 0) {
                    break Label_0076;
                }
                if (n2 != 0) {
                    break Label_0076;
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
                n3 = this.Vulcan_B.getMovementViolations();
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final int j = n3;
        Label_0133: {
            long n4 = 0L;
            int n5 = 0;
            Label_0131: {
                try {
                    n4 = lcmp(System.currentTimeMillis() - this.Vulcan_t, 60000L);
                    n5 = vulcan_S;
                    if (longValue < 0L) {
                        break Label_0133;
                    }
                    if (n5 == 0) {
                        break Label_0133;
                    }
                    if (n4 >= 0) {
                        break Label_0131;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
                if (longValue >= 0L) {
                    return;
                }
            }
            try {
                final int vulcan_qx = Vulcan__j.Vulcan_qx;
                if (n4 > n5) {
                    this.Vulcan_s(new Object[] { ImprobableB.b + j, l });
                    this.Vulcan_t = System.currentTimeMillis();
                }
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 113);
        final char[] charArray = "b\u0004|4\u0013\fG{=c>\u0012\b]f\u0004d\"C".toCharArray();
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
                        case 0 -> 126;
                        case 1 -> 26;
                        case 2 -> 123;
                        case 3 -> 32;
                        case 4 -> 15;
                        case 5 -> 24;
                        default -> 88;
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
