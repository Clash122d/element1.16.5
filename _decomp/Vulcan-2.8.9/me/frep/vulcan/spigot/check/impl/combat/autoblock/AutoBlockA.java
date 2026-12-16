// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.combat.autoblock;

import me.frep.vulcan.spigot.Vulcan_D;
import io.github.repooper.packetevents.packetwrappers.play.in.useentity.WrappedPacketInUseEntity$EntityUseAction;
import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Auto Block", type = 'A', complexType = "Sequence", description = "Attacked while sending BlockPlace packet.")
public class AutoBlockA extends AbstractCheck
{
    public AutoBlockA(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long l = n ^ 0x4FCF22074B3CL;
        final long i = n ^ 0x3071D205CD03L;
        final long j = n ^ 0x2A4C49570155L;
        final long k = n ^ 0x5C9757579BD7L;
        final int[] vulcan__ = AutoBlockD.Vulcan__();
        if (vulcan_QF.Vulcan_U(new Object[] { j }) && this.Vulcan_B.Vulcan_y(new Object[0]).Vulcan_M(new Object[] { l }) == WrappedPacketInUseEntity$EntityUseAction.ATTACK) {
            final boolean vulcan_L = this.Vulcan_B.Vulcan_F(new Object[0]).Vulcan_L(new Object[0]);
            final boolean vulcan_H = this.Vulcan_H(new Object[] { { Vulcan_D.CLIENT_VERSION }, k });
            Label_0198: {
                try {
                    final boolean b2;
                    final boolean b = b2 = vulcan_L;
                    if (longValue <= 0L || vulcan__ != null) {
                        break Label_0198;
                    }
                    if (!b) {
                        return;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                boolean b2 = vulcan_H;
                try {
                    if (!b2) {
                        this.Vulcan_x(new Object[] { i });
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
