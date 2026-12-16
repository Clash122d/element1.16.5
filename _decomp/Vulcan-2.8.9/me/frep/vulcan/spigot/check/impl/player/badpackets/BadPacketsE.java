// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.check.impl.player.badpackets;

import org.bukkit.entity.Player;
import io.github.repooper.packetevents.packetwrappers.play.in.useentity.WrappedPacketInUseEntity;
import me.frep.vulcan.spigot.Vulcan_D;
import me.frep.vulcan.spigot.Vulcan_QF;
import me.frep.vulcan.spigot.Vulcan_eR;
import me.frep.vulcan.spigot.check.api.CheckInfo;
import me.frep.vulcan.spigot.check.AbstractCheck;

@CheckInfo(name = "Bad Packets", type = 'E', complexType = "Interact", description = "Interacted with themselves.")
public class BadPacketsE extends AbstractCheck
{
    public BadPacketsE(final Vulcan_eR vulcan_eR) {
        super(vulcan_eR);
    }
    
    @Override
    public void Vulcan_Z(final Object[] array) {
        final long longValue = (long)array[0];
        final Vulcan_QF vulcan_QF = (Vulcan_QF)array[1];
        final long n = longValue;
        final long l = n ^ 0x3071D205CD03L;
        final long i = n ^ 0x81D722D2F54L;
        final long j = n ^ 0x2A4C49570155L;
        final long k = n ^ 0x5C9757579BD7L;
        final String vulcan_m = BadPacketsZ.Vulcan_m();
        if (vulcan_QF.Vulcan_U(new Object[] { j })) {
            final WrappedPacketInUseEntity vulcan_y = this.Vulcan_B.Vulcan_y(new Object[0]);
            final boolean vulcan_H = this.Vulcan_H(new Object[] { { Vulcan_D.SPECTATOR }, k });
            Label_0193: {
                int vulcan_M = 0;
                Label_0184: {
                    int n2;
                    try {
                        n2 = (vulcan_M = vulcan_y.Vulcan_M(new Object[] { i }));
                        if (longValue <= 0L || vulcan_m != null) {
                            break Label_0193;
                        }
                        final BadPacketsE badPacketsE = this;
                        final Vulcan_eR vulcan_eR = badPacketsE.Vulcan_B;
                        final int n3 = 0;
                        final Object[] array2 = new Object[n3];
                        final Player player = vulcan_eR.Vulcan_h(array2);
                        final int n4 = player.getEntityId();
                        if (n2 == n4) {
                            break Label_0184;
                        }
                        return;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final BadPacketsE badPacketsE = this;
                        final Vulcan_eR vulcan_eR = badPacketsE.Vulcan_B;
                        final int n3 = 0;
                        final Object[] array2 = new Object[n3];
                        final Player player = vulcan_eR.Vulcan_h(array2);
                        final int n4 = player.getEntityId();
                        if (n2 != n4) {
                            return;
                        }
                        vulcan_M = (vulcan_H ? 1 : 0);
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (vulcan_M == 0) {
                        this.Vulcan_x(new Object[] { l });
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
