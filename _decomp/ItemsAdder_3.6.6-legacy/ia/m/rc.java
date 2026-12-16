// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.function.Consumer;
import org.bukkit.scheduler.BukkitRunnable;

class rC extends BukkitRunnable
{
    final /* synthetic */ Consumer Uf;
    
    rC(final Consumer uf) {
        this.Uf = uf;
    }
    
    public void run() {
        this.Uf.accept(this);
    }
}
