// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bossbar;

import java.util.Iterator;
import org.bukkit.entity.Player;
import java.util.List;
import javax.annotation.Nonnull;
import me.lucko.helper.terminable.Terminable;

public interface BossBar extends Terminable
{
    @Nonnull
    String title();
    
    @Nonnull
    BossBar title(@Nonnull final String p0);
    
    double progress();
    
    @Nonnull
    BossBar progress(final double p0);
    
    @Nonnull
    BossBarColor color();
    
    @Nonnull
    BossBar color(@Nonnull final BossBarColor p0);
    
    @Nonnull
    BossBarStyle style();
    
    @Nonnull
    BossBar style(@Nonnull final BossBarStyle p0);
    
    boolean visible();
    
    @Nonnull
    BossBar visible(final boolean p0);
    
    @Nonnull
    List<Player> players();
    
    void addPlayer(@Nonnull final Player p0);
    
    void removePlayer(@Nonnull final Player p0);
    
    default void addPlayers(@Nonnull final Iterable<Player> players) {
        for (final Player player : players) {
            this.addPlayer(player);
        }
    }
    
    default void removePlayers(@Nonnull final Iterable<Player> players) {
        for (final Player player : players) {
            this.removePlayer(player);
        }
    }
    
    void removeAll();
    
    void close();
}
