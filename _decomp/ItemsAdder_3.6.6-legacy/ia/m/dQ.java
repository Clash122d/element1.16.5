// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.HashMap;

public class dq
{
    public final HashMap<UUID, HashMap<Integer, ff>> rI;
    public final HashMap<Player, BossBar> rJ;
    
    public dq() {
        this.rI = new HashMap<UUID, HashMap<Integer, ff>>();
        this.rJ = new HashMap<Player, BossBar>();
    }
    
    public void gj() {
        this.rJ.clear();
        this.rI.clear();
    }
    
    public BossBar ah(final Player key) {
        return this.rJ.get(key);
    }
    
    public void ai(final Player key) {
        this.rJ.remove(key);
    }
    
    public void a(final eL el, final Player player, final boolean b) {
        if (el == null) {
            return;
        }
        final HashMap hashMap = this.rI.get(player.getUniqueId());
        if (hashMap != null) {
            final ff ff = (ff)hashMap.get(el.uA);
            if (ff != null) {
                ff.a(b, player);
            }
        }
    }
    
    public void a(final eL el, final Player player, final boolean b, final int n) {
        if (el == null) {
            return;
        }
        final HashMap hashMap = this.rI.get(player.getUniqueId());
        if (hashMap != null && hashMap.get(el.uA) != null) {
            rA.b(() -> ff.a(b2, player2), n);
        }
    }
}
