// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.target;

import java.util.Objects;
import org.bukkit.entity.HumanEntity;

public class PlayerTarget implements Target
{
    private final HumanEntity player;
    
    @Deprecated
    public PlayerTarget(final HumanEntity player) {
        this.player = Objects.requireNonNull(player);
    }
    
    public HumanEntity getPlayer() {
        return this.player;
    }
    
    @Override
    public String toString() {
        return this.getPlayer().getName();
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.player);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlayerTarget)) {
            return false;
        }
        final PlayerTarget that = (PlayerTarget)obj;
        return Objects.equals(this.getPlayer(), that.getPlayer());
    }
}
