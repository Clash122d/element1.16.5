// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'O', description = "Negative HeldItemSlot packet.")
public class BadPacketsO extends AbstractCheck
{
    private static final String b;
    
    public BadPacketsO(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long l = n ^ 0x5AE22BD6F3F3L;
        if (vulcan_QF.Vulcan_g(new Object[] { n ^ 0x7C809357FBAL })) {
            final int vulcan_X = this.Vulcan_B.Vulcan_c(new Object[0]).Vulcan_X(new Object[0]);
            try {
                if (longValue >= 0L) {
                    if (vulcan_X < 0) {
                        this.Vulcan_s(new Object[] { BadPacketsO.b + vulcan_X, l });
                    }
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 7);
        final char[] charArray = "+ho%}".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0127: {
                if (length > 1) {
                    break Label_0127;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 95;
                        case 1 -> 3;
                        case 2 -> 7;
                        case 3 -> 86;
                        case 4 -> 71;
                        case 5 -> 79;
                        default -> 30;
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
