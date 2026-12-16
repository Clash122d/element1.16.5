// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.queue;

import lombok.Generated;
import java.util.Objects;
import org.bukkit.Location;
import me.realized.duels.setting.CachedInfo;
import org.bukkit.entity.Player;

public class QueueEntry
{
    private final Player player;
    private final CachedInfo info;
    
    QueueEntry(final Player player, final Location location, final String duelzone) {
        this.player = player;
        this.info = new CachedInfo(location, duelzone);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final QueueEntry that = (QueueEntry)other;
        return Objects.equals(this.player, that.player);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.player);
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public CachedInfo getInfo() {
        return this.info;
    }
}
