// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.improbable;

import me.frep.vulcan.spigot.Vulcan__j;
import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Improbable", type = 'F', complexType = "Scaffold", description = "Too many combined Scaffold violations.")
public class ImprobableF extends AbstractCheck
{
    private long Vulcan_F;
    private static int Vulcan_f;
    private static final String b;
    
    public ImprobableF(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long l = n ^ 0x5AE22BD6F3F3L;
        final long i = n ^ 0x42951C5E3CD3L;
        final int vulcan_S = Vulcan_S();
        int n3 = 0;
        Label_0074: {
            int n2;
            try {
                n2 = (n3 = (vulcan_QF.Vulcan_s(new Object[] { i }) ? 1 : 0));
                if (vulcan_S == 0) {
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
                n3 = this.Vulcan_B.getScaffoldViolations();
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
                    n4 = lcmp(System.currentTimeMillis() - this.Vulcan_F, 60000L);
                    n5 = vulcan_S;
                    if (longValue < 0L) {
                        break Label_0131;
                    }
                    if (n5 == 0) {
                        break Label_0131;
                    }
                    if (n4 >= 0) {
                        break Label_0129;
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
                final int vulcan_iK = Vulcan__j.Vulcan_iK;
                if (n4 > n5) {
                    this.Vulcan_s(new Object[] { ImprobableF.b + j, l });
                    this.Vulcan_F = System.currentTimeMillis();
                }
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
    }
    
    public static void Vulcan_M(final int vulcan_f) {
        ImprobableF.Vulcan_f = vulcan_f;
    }
    
    public static int Vulcan_I() {
        return ImprobableF.Vulcan_f;
    }
    
    public static int Vulcan_S() {
        final int vulcan_I = Vulcan_I();
        try {
            if (vulcan_I == 0) {
                return 2;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        if (Vulcan_S() == 0) {
            Vulcan_M(4);
        }
        int n3;
        int n2;
        final int n = n2 = (n3 = 73);
        final char[] charArray = "\\i\u001a\u0011`\u0007VK\\\u0012\u0018j\tNFe\u0015\u0004;".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0140: {
                if (length > 1) {
                    break Label_0140;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 102;
                        case 1 -> 67;
                        case 2 -> 50;
                        case 3 -> 62;
                        case 4 -> 79;
                        case 5 -> 33;
                        default -> 115;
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
