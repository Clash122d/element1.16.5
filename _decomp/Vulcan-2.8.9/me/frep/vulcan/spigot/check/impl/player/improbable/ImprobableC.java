// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.improbable;

import me.frep.vulcan.spigot.Vulcan__j;
import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Improbable", type = 'C', complexType = "Player", description = "Too many combined player violations.")
public class ImprobableC extends AbstractCheck
{
    private long Vulcan_p;
    private static final String b;
    
    public ImprobableC(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long l = n ^ 0x5AE22BD6F3F3L;
        final long i = n ^ 0x42951C5E3CD3L;
        final int vulcan_I = ImprobableF.Vulcan_I();
        int n3 = 0;
        Label_0074: {
            int n2;
            try {
                n2 = (n3 = (vulcan_QF.Vulcan_s(new Object[] { i }) ? 1 : 0));
                if (vulcan_I != 0) {
                    break Label_0074;
                }
                if (n2 != 0) {
                    break Label_0074;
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
                n3 = this.Vulcan_B.getPlayerViolations();
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final int j = n3;
        Label_0131: {
            long n4 = 0L;
            int n5 = 0;
            Label_0129: {
                try {
                    n4 = lcmp(System.currentTimeMillis() - this.Vulcan_p, 60000L);
                    n5 = vulcan_I;
                    if (longValue <= 0L) {
                        break Label_0131;
                    }
                    if (n5 != 0) {
                        break Label_0131;
                    }
                    if (n4 >= 0) {
                        break Label_0129;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
                if (longValue > 0L) {
                    return;
                }
            }
            try {
                final int vulcan_E = Vulcan__j.Vulcan_E;
                if (n4 > n5) {
                    this.Vulcan_s(new Object[] { ImprobableC.b + j, l });
                    this.Vulcan_p = System.currentTimeMillis();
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
        final int n = n2 = (n3 = 121);
        final char[] charArray = "DO*]i1_]L'Ex*fZPv".toCharArray();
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
                        case 0 -> 77;
                        case 1 -> 90;
                        case 2 -> 50;
                        case 3 -> 93;
                        case 4 -> 117;
                        case 5 -> 58;
                        default -> 112;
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
