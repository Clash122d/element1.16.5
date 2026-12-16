// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.aim;

import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Aim", type = 'R', complexType = "Divisor X", description = "Subtle aim assist modifications.")
public class AimR extends AbstractCheck
{
    public AimR(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long l = longValue ^ 0x145E1C092427L;
        final int vulcan_d = AimY.Vulcan_d();
        int n2 = 0;
        Label_0067: {
            int n;
            try {
                n = (n2 = (vulcan_QF.Vulcan_n(new Object[] { l }) ? 1 : 0));
                if (vulcan_d != 0) {
                    break Label_0067;
                }
                if (n != 0) {
                    break Label_0067;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (n == 0) {
                    return;
                }
                n2 = this.Vulcan_j(new Object[0]);
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        if (n2 < 3) {}
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
