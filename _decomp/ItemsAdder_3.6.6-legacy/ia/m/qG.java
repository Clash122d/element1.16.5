// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.scheduler.BukkitRunnable;

class qG extends BukkitRunnable
{
    final /* synthetic */ PlayerJoinEvent Sl;
    final /* synthetic */ qF Sm;
    
    qG(final qF sm, final PlayerJoinEvent sl) {
        this.Sm = sm;
        this.Sl = sl;
    }
    
    public void run() {
        if (this.Sm.Sf.QN.Qy && !this.Sm.Si) {
            this.Sm.bB(this.Sl.getPlayer());
            this.cancel();
        }
    }
}
