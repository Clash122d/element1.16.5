// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'C', complexType = "Pitch", description = "Impossible pitch.")
public class BadPacketsC extends AbstractCheck
{
    private static final String b;
    
    public BadPacketsC(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long l = n ^ 0x5AE22BD6F3F3L;
        if (vulcan_QF.Vulcan_n(new Object[] { n ^ 0x145E1C092427L })) {
            final float vulcan_o = this.Vulcan_B.Vulcan_j(new Object[0]).Vulcan_o(new Object[0]);
            try {
                if (longValue >= 0L) {
                    if (Math.abs(vulcan_o) > 90.0f) {
                        this.Vulcan_s(new Object[] { BadPacketsC.b + vulcan_o, l });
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
        final int n = n2 = (n3 = 74);
        final char[] charArray = "\u0004MF`[)".toCharArray();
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
                        case 0 -> 62;
                        case 1 -> 110;
                        case 2 -> 120;
                        case 3 -> 73;
                        case 4 -> 121;
                        case 5 -> 94;
                        default -> 10;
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
