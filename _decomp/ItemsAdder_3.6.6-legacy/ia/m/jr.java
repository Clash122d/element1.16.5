// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.Sound;
import org.bukkit.Material;
import org.bukkit.block.Block;

public interface jR
{
    void f(final Block p0, final eJ p1);
    
    Sound y(final Material p0);
    
    Sound z(final Material p0);
    
    default Sound A(final Material material) {
        return null;
    }
    
    default Sound B(final Material material) {
        return null;
    }
    
    default Sound C(final Material material) {
        return null;
    }
    
    boolean a(final Player p0, final Location p1, final Material p2);
    
    void bf(final Block p0);
    
    void bg(final Block p0);
    
    void bh(final Block p0);
    
    void l(final Block p0, final boolean p1);
    
    @Deprecated
    void bi(final Block p0);
    
    boolean bj(final Block p0);
    
    void c(final Block p0, final int p1);
    
    default void bk(final Block block) {
        this.c(block, 0);
    }
}
