// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.Chunk;
import org.bukkit.Location;
import java.util.List;
import org.bukkit.block.Block;
import org.bukkit.Color;

public interface kA<T>
{
    @Deprecated
    void a(final String p0, final String p1, final Color p2);
    
    Object s(final String p0, final String p1);
    
    Object bm(final Block p0);
    
    default String bn(final Block block) {
        return null;
    }
    
    void d(final Block p0, final String p1, final String p2);
    
    void a(final List<Block> p0, final String p1, final String p2);
    
    void b(final List<Location> p0, final String p1, final String p2);
    
    void b(final Location p0, final String p1, final String p2);
    
    void a(final Location p0, final String p1, final String p2, final boolean p3);
    
    void E(final Location p0);
    
    void a(final Chunk p0, final Location p1);
    
    void a(final T p0, final Location p1);
    
    void a(final Chunk p0, final Player p1);
    
    default void a(final World world, final int n, final int n2, final Player player) {
        this.a(world.getChunkAt(n >> 4, n2 >> 4), player);
    }
}
