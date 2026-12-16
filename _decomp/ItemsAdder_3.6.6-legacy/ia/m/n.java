// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.UUID;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public abstract class N
{
    final Plugin cr;
    final G cs;
    
    protected N(final Plugin cr, final G cs) {
        this.cr = cr;
        this.cs = cs;
    }
    
    public void p(final Player player) {
    }
    
    public boolean q(final Player player) {
        return true;
    }
    
    public abstract boolean b(final Player p0, final String p1);
    
    public abstract void a(final Player p0, final String p1, final int p2);
    
    public abstract void c(final Player p0, final String p1);
    
    public abstract void d(final Player p0, final String p1);
    
    public abstract int b(final Player p0, final String p1, final int p2);
    
    public abstract void a(final Player p0, final String p1, final float p2);
    
    public abstract float b(final Player p0, final String p1, final float p2);
    
    public abstract int e(final Player p0, final String p1);
    
    void a(final UUID uuid) {
    }
    
    public void O() {
    }
    
    public void g(final boolean b) {
    }
}
