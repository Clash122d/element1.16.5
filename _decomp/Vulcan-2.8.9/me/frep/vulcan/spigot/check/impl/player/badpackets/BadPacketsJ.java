// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import me.frep.vulcan.spigot.Vulcan_D;
import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'J', complexType = "Held Item Slot", description = "Sent HeldItemSlot while placing.")
public class BadPacketsJ extends AbstractCheck
{
    public BadPacketsJ(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long l = n ^ 0x3071D205CD03L;
        final long i = n ^ 0x7C809357FBAL;
        final long j = n ^ 0x5C9757579BD7L;
        final String vulcan_m = BadPacketsZ.Vulcan_m();
        boolean b2 = false;
        Label_0083: {
            boolean b;
            try {
                b = (b2 = vulcan_QF.Vulcan_g(new Object[] { i }));
                if (vulcan_m != null) {
                    break Label_0083;
                }
                if (b) {
                    break Label_0083;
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
                b2 = this.Vulcan_B.Vulcan_F(new Object[0]).Vulcan_L(new Object[0]);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final int n2 = b2 ? 1 : 0;
        final boolean vulcan_H = this.Vulcan_H(new Object[] { { Vulcan_D.CLIENT_VERSION, Vulcan_D.SERVER_VERSION, Vulcan_D.CREATIVE, Vulcan_D.SPECTATOR }, j });
        boolean b3 = false;
        Label_0183: {
            try {
                b3 = vulcan_H;
                if (vulcan_m != null) {
                    break Label_0183;
                }
                if (b3) {
                    return;
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        if (b3) {
            this.Vulcan_x(new Object[] { l });
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
