// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.function.Consumer;
import org.bukkit.scheduler.BukkitRunnable;

class rB extends BukkitRunnable
{
    final /* synthetic */ Consumer Ue;
    
    rB(final Consumer ue) {
        this.Ue = ue;
    }
    
    public void run() {
        this.Ue.accept(this);
    }
}
