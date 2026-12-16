// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import java.lang.ref.WeakReference;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import java.util.UUID;
import java.util.HashMap;

class M
{
    private static final HashMap<UUID, M> ce;
    public long cf;
    public long cg;
    public long ch;
    public long ci;
    public long cj;
    public long ck;
    public long cl;
    public long cm;
    public long cn;
    public BlockFace co;
    public Block cp;
    private WeakReference<Entity> cq;
    
    M() {
        this.cq = new WeakReference<Entity>(null);
    }
    
    public static M m(final Player player) {
        return M.ce.get(player.getUniqueId());
    }
    
    public static M n(final Player player) {
        return M.ce.put(player.getUniqueId(), new M());
    }
    
    public static void o(final Player player) {
        M.ce.remove(player.getUniqueId());
    }
    
    public void a(final Entity referent) {
        this.cq = new WeakReference<Entity>(referent);
    }
    
    public Entity N() {
        return this.cq.get();
    }
    
    static {
        ce = new HashMap<UUID, M>();
    }
}
