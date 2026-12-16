// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.tracking;

import me.filoghost.holographicdisplays.core.placeholder.PlaceholderException;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.core.placeholder.registry.PlaceholderExpansion;
import me.filoghost.holographicdisplays.core.tick.TickExpiringValue;

abstract class ActivePlaceholder implements TickExpiringValue
{
    @Nullable
    private final PlaceholderExpansion source;
    private long lastRequestTick;
    
    ActivePlaceholder(@Nullable final PlaceholderExpansion source) {
        this.source = source;
        this.lastRequestTick = -1L;
    }
    
    @Nullable
    final PlaceholderExpansion getSource() {
        return this.source;
    }
    
    @Override
    public final long getLastUseTick() {
        return this.lastRequestTick;
    }
    
    @Nullable
    final String computeReplacement(@Nullable final Player player, final long currentTick) throws PlaceholderException {
        this.lastRequestTick = currentTick;
        return this.doComputeReplacement(player, currentTick);
    }
    
    abstract boolean isIndividual();
    
    @Nullable
    abstract String doComputeReplacement(final Player p0, final long p1) throws PlaceholderException;
}
