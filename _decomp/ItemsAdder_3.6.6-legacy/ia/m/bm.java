// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import dev.lone.itemsadder.Main;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;

public class bm implements bn, Cloneable
{
    public final int lP;
    public final float lQ;
    public final int lR;
    public final int lS;
    protected int lG;
    
    public bm(final int lp, final float lq, final int lr, final int ls) {
        this.lG = 0;
        this.lP = lp;
        this.lQ = lq;
        this.lR = lr;
        this.lS = ls;
    }
    
    public bm dQ() {
        try {
            return (bm)super.clone();
        }
        catch (final CloneNotSupportedException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    @Override
    public void a(final aZ az, final Player player, final int n) {
        if (this.b(az, player, n)) {
            this.c(az, player, n);
        }
    }
    
    boolean b(final aZ az, final Player player, final int n) {
        if (player.getGameMode() == GameMode.CREATIVE) {
            return false;
        }
        if (!az.d(player.getWorld())) {
            return false;
        }
        this.lG += n;
        if (this.lG < this.lP) {
            return false;
        }
        this.lG = 0;
        return this.lR == -1 || this.lS == -1 || (player.getLocation().getBlock().getLightFromSky() >= this.lR && player.getLocation().getBlock().getLightFromSky() <= this.lS);
    }
    
    void c(final aZ az, final Player player, final int n) {
        az.a(G.k().aV.b(player, az.lm, az.dE()) + this.lQ, player);
        G.k().aW.L(player);
        if (Main.Aw.cP("debug.huds.log-triggers")) {
            ru.dT("GenericOverTime " + this.lQ);
        }
    }
}
